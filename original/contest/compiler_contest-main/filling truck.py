import z3

print("=== PART 1 ===")

N = z3.IntVector('N', 8) # Number of Nuzzle pallets on each truck
P = z3.IntVector('P', 8) # Number of Prittle pallets on each truck
S = z3.IntVector('S', 3) # Number of Skipple pallets on each refrigerated truck
C = z3.IntVector('C', 8) # Number of Crottle pallets on each truck
D = z3.IntVector('D', 8) # Number of Dupple pallets on each truck

conditions = []

# Non-negativity constraints
for i in range(8):
    conditions.append(N[i] >= 0)
    conditions.append(P[i] >= 0)
    conditions.append(C[i] >= 0)
    conditions.append(D[i] >= 0)

for i in range(3):
    conditions.append(S[i] >= 0)

# Weight constraints (8000kg capacity per truck)
for i in range(8):
    if i < 3:  # refrigerated trucks
        conditions.append(800*N[i] + 1100*P[i] + 1000*S[i] + 2500*C[i] + 200*D[i] <= 8000)
    else:  # non-refrigerated trucks
        conditions.append(800*N[i] + 1100*P[i] + 2500*C[i] + 200*D[i] <= 8000)

# Package count constraints (max 8 packages per truck)
for i in range(8):
    if i < 3:  # refrigerated trucks
        conditions.append(N[i] + P[i] + S[i] + C[i] + D[i] <= 8)
    else:  # non-refrigerated trucks
        conditions.append(N[i] + P[i] + C[i] + D[i] <= 8)

# Minimum delivery requirements
conditions.append(z3.Sum(N) >= 4)  # At least 4 Nuzzle packages
conditions.append(z3.Sum(P) >= 1)  # At least 1 Prittle package
conditions.append(z3.Sum(S) >= 8)  # At least 8 Skipple packages (only on refrigerated trucks)
conditions.append(z3.Sum(C) >= 10) # At least 10 Crottle packages
conditions.append(z3.Sum(D) >= 20) # At least 20 Dupple packages

# No 2 Nuzzle packages in same truck (max 1 per truck)
for i in range(8):
    conditions.append(N[i] <= 1)

# Use optimizer instead of binary search
opt = z3.Optimize()
opt.add(conditions)
opt.maximize(z3.Sum(P))

if opt.check() == z3.sat:
    m = opt.model()
    total_prittles = sum([m.evaluate(P[i]).as_long() for i in range(8)])
else:
    total_prittles = 0
    m = None

print(f"We can transport at most {total_prittles} Prittle pallets.")
print()
print("A satisfying arrangement is as follows.")
for i in range(8):
    print(f"Truck {i}:")
    print(f"  {m.evaluate(P[i])} pallets of Prittles")
    print(f"  {m.evaluate(N[i])} pallets of Nuzzles")
    print(f"  {m.evaluate(C[i])} pallets of Crottles")
    print(f"  {m.evaluate(D[i])} pallets of Dupples")
    if (i < 3):
        print(f"  {m.evaluate(S[i])} pallets of Skipples")
    print()

print("\n=== PART 2 ===")

# Reset variables for part 2
N2 = z3.IntVector('N2', 8) # Number of Nuzzle pallets on each truck
P2 = z3.IntVector('P2', 8) # Number of Prittle pallets on each truck
S2 = z3.IntVector('S2', 3) # Number of Skipple pallets on each refrigerated truck
C2 = z3.IntVector('C2', 8) # Number of Crottle pallets on each truck
D2 = z3.IntVector('D2', 8) # Number of Dupple pallets on each truck

conditions2 = []

# Non-negativity constraints
for i in range(8):
    conditions2.append(N2[i] >= 0)
    conditions2.append(P2[i] >= 0)
    conditions2.append(C2[i] >= 0)
    conditions2.append(D2[i] >= 0)

for i in range(3):
    conditions2.append(S2[i] >= 0)

# Weight constraints (8000kg capacity per truck)
for i in range(8):
    if i < 3:  # refrigerated trucks
        conditions2.append(800*N2[i] + 1100*P2[i] + 1000*S2[i] + 2500*C2[i] + 200*D2[i] <= 8000)
    else:  # non-refrigerated trucks
        conditions2.append(800*N2[i] + 1100*P2[i] + 2500*C2[i] + 200*D2[i] <= 8000)

# Package count constraints (max 8 packages per truck)
for i in range(8):
    if i < 3:  # refrigerated trucks
        conditions2.append(N2[i] + P2[i] + S2[i] + C2[i] + D2[i] <= 8)
    else:  # non-refrigerated trucks
        conditions2.append(N2[i] + P2[i] + C2[i] + D2[i] <= 8)

# Minimum delivery requirements
conditions2.append(z3.Sum(N2) >= 4)  # At least 4 Nuzzle packages
conditions2.append(z3.Sum(P2) >= 1)  # At least 1 Prittle package
conditions2.append(z3.Sum(S2) >= 8)  # At least 8 Skipple packages (only on refrigerated trucks)
conditions2.append(z3.Sum(C2) >= 10) # At least 10 Crottle packages
conditions2.append(z3.Sum(D2) >= 20) # At least 20 Dupple packages

# No 2 Nuzzle packages in same truck (max 1 per truck)
for i in range(8):
    conditions2.append(N2[i] <= 1)

# NEW CONSTRAINT: Prittles and Crottles cannot be in the same truck
for i in range(8):
    conditions2.append(z3.Or(P2[i] == 0, C2[i] == 0))

# Use optimizer
opt2 = z3.Optimize()
opt2.add(conditions2)
opt2.maximize(z3.Sum(P2))

if opt2.check() == z3.sat:
    m2 = opt2.model()
    total_prittles2 = sum([m2.evaluate(P2[i]).as_long() for i in range(8)])
else:
    total_prittles2 = 0
    m2 = None

print(f"We can transport at most {total_prittles2} Prittle pallets.")
print()
print("A satisfying arrangement is as follows.")
for i in range(8):
    print(f"Truck {i}:")
    print(f"  {m2.evaluate(P2[i])} pallets of Prittles")
    print(f"  {m2.evaluate(N2[i])} pallets of Nuzzles")
    print(f"  {m2.evaluate(C2[i])} pallets of Crottles")
    print(f"  {m2.evaluate(D2[i])} pallets of Dupples")
    if (i < 3):
        print(f"  {m2.evaluate(S2[i])} pallets of Skipples")
    print()