package com.bourse.wealthwise.domain.services;

import com.bourse.wealthwise.domain.entity.action.BaseAction;
import com.bourse.wealthwise.domain.entity.portfolio.Portfolio;
import com.bourse.wealthwise.domain.entity.security.OwnedSecurity;
import com.bourse.wealthwise.domain.entity.security.Security;
import com.bourse.wealthwise.domain.entity.security.SecurityChange;
import com.bourse.wealthwise.repository.ActionRepository;
import com.bourse.wealthwise.repository.PortfolioRepository;
import com.bourse.wealthwise.repository.SecurityPriceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SecurityActionService {

    private final ActionRepository actionRepository;
    private final SecurityPriceRepository securityPriceRepository;
    private final PortfolioRepository portfolioRepository;

    public List<OwnedSecurity> getSecurityForPortfolio(String portfolioId, LocalDateTime localDateTime) {
        Portfolio portfolio = portfolioRepository.findById(portfolioId)
                .orElseThrow(() -> new IllegalArgumentException("Portfolio not found"));

        List<BaseAction> actions = actionRepository.findAllActionsOf(portfolio.getUuid())
                .stream()
                .filter(action -> action.getDatetime() != null && action.getDatetime().isBefore(localDateTime))
                .toList();

        Map<Security, BigInteger> securityVolumeMap = new HashMap<>();

        for (BaseAction action : actions) {
            List<SecurityChange> securityChanges = action.getSecurityChanges();
            for (SecurityChange change : securityChanges) {
                Security security = change.getSecurity();
                BigInteger volumeChange = change.getVolumeChange();

                // Sum up the volume per security
                securityVolumeMap.merge(security, volumeChange, BigInteger::add);
            }
        }

        // Build OwnedSecurity list
        List<OwnedSecurity> result = securityVolumeMap.entrySet().stream()
                .map(entry -> {
                    Security security = entry.getKey();
                    BigInteger volume = entry.getValue();
                    Double val = securityPriceRepository.getPrice(security.getIsin(), localDateTime.toLocalDate())
                            .orElse((double) 0);


                    return new OwnedSecurity(val, volume, security);
                })
                .sorted(Comparator.comparing(
                        o -> Optional.ofNullable(o.getSecurity())
                                .map(Security::getName)
                                .orElse("")
                ))
                .toList();

        return result;
    }
}