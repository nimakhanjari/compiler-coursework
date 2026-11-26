from z3 import *

def crashed_ns(n_val):
    s = Solver()

    a = [Int(f"a_{i}") for i in range(11)]
    b = [Int(f"b_{i}") for i in range(11)]
    branch = [Bool(f"branch_{i}") for i in range(10)]

    s.add(a[0] == 1)
    s.add(b[0] == 1)

    for i in range(10):
        a_if_stmt = a[i] + 2 * b[i]
        a_else_stmt = a[i] + (i + 1)

        b_if_stmt = b[i] + (i + 1)
        b_else_stmt = a[i] + b[i]

        s.add(If(branch[i], And(a[i+1] == a_if_stmt, b[i+1] == b_if_stmt), And(a[i+1] == a_else_stmt, b[i+1] == b_else_stmt)))

    s.add(b[10] == 600 + n_val)

    return s.check() == sat

m = ""
for i in range(1,11):
    if(crashed_ns(i)):
        m += str(i)

print(m)