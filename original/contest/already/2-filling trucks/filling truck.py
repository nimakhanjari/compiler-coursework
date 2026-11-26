import z3

N = z3.IntVector('N', 8) # Number of Nuzzle pallets on each truck
P = z3.IntVector('P', 8) # Number of Prittle pallets on each truck
S = z3.IntVector('S', 3) # Number of Skipple pallets on each refridgerated truck
C = z3.IntVector('C', 8) # Number of Crottle pallets on each truck
D = z3.IntVector('D', 8) # Number of Dupple pallets on each truck

# TODO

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
    print(f"{m.evaluate(P[i])} pallets of Prittles")
    print(f"{m.evaluate(N[i])} pallets of Nuzzles")
    print(f"{m.evaluate(C[i])} pallets of Crottles")
    print(f"{m.evaluate(D[i])} pallets of Dupples")
    if (i < 3):
        print(f"{m.evaluate(S[i])} pallets of Skipples")
