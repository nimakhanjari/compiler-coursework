from z3 import *

def solve_sudoku(grid):
    # Create a 9×9 matrix of Int variables X[i][j]
    X = [[int(f'x_{i}_{j}') for j in range(9)] for i in range(9)]
    s = Solver()

    # 1) Cell domains: each X[i][j] is between 1 and 9
    for i in range(9):
        for j in range(9):
            s.add(And(1 <= X[i][j], X[i][j] <= 9))

    # 2) Row and column constraints: all entries in each row and each column are distinct
    for i in range(9):
        s.add(Distinct(X[i]))                      # row i
        s.add(Distinct([X[j][i] for j in range(9)]))  # column i

    # 3) 3×3-block constraints: each block of 3×3 must also have distinct numbers
    for bi in range(3):
        for bj in range(3):
            block = [X[r][c]
                     for r in range(3*bi, 3*bi + 3)
                     for c in range(3*bj, 3*bj + 3)]
            s.add(Distinct(block))

    # 4) Given clues: if grid[i][j] != 0, then X[i][j] must equal that clue
    for i in range(9):
        for j in range(9):
            if grid[i][j] != 0:
                s.add(X[i][j] == grid[i][j])

    # 5) "o" (consecutive) constraints: adjacent cells whose difference is exactly 1
    # Row 0
    s.add(Abs(X[0][1] - X[0][2]) == 1)
    s.add(Abs(X[0][3] - X[0][4]) == 1)
    s.add(Abs(X[0][6] - X[0][7]) == 1)
    
    # Row 1
    #s.add(Abs(X[1][5] - X[1][6]) == 1)
    
    # Row 2
    s.add(Abs(X[2][1] - X[2][2]) == 1)
    s.add(Abs(X[2][3] - X[2][4]) == 1)
    s.add(Abs(X[2][4] - X[2][5]) == 1)
    #s.add(Abs(X[2][6] - X[2][7]) == 1)
    
    # Row 3
    #s.add(Abs(X[3][6] - X[3][7]) == 1)
    
    # Row 4
    s.add(Abs(X[4][0] - X[4][1]) == 1)
    s.add(Abs(X[4][1] - X[4][2]) == 1)
    s.add(Abs(X[4][3] - X[4][4]) == 1)
    s.add(Abs(X[4][5] - X[4][6]) == 1)
    s.add(Abs(X[4][7] - X[4][8]) == 1)
    
    # Row 5
    #s.add(Abs(X[5][1] - X[5][2]) == 1)
    s.add(Abs(X[5][2] - X[5][3]) == 1)
    #s.add(Abs(X[5][5] - X[5][6]) == 1)
    #s.add(Abs(X[5][6] - X[5][7]) == 1)
    
    # Row 6
    s.add(Abs(X[6][2] - X[6][3]) == 1)
    
    # Row 7
    s.add(Abs(X[7][5] - X[7][6]) == 1)
    
    # Vertical consecutive constraints
    s.add(Abs(X[3][2] - X[4][2]) == 1)
    s.add(Abs(X[5][2] - X[6][2]) == 1)
    
    s.add(Abs(X[5][3] - X[6][3]) == 1)
    
    s.add(Abs(X[0][5] - X[1][5]) == 1)
    s.add(Abs(X[5][5] - X[6][5]) == 1)
    
    s.add(Abs(X[1][6] - X[2][6]) == 1)
    s.add(Abs(X[2][6] - X[3][6]) == 1)
    s.add(Abs(X[3][6] - X[4][6]) == 1)
    s.add(Abs(X[5][6] - X[6][6]) == 1)
    
    s.add(Abs(X[2][8] - X[3][8]) == 1)
    s.add(Abs(X[3][8] - X[4][8]) == 1)

    # 6) "<" constraints: chains of strictly increasing cells
    # Row 1
    s.add(X[1][3] < X[1][4])
    s.add(X[1][4] < X[1][5])
    s.add(X[1][5] < X[1][6])
    s.add(X[1][6] < X[1][7])
    s.add(X[1][7] < X[1][8])
    
    # Row 3
    s.add(X[3][0] < X[3][1])
    s.add(X[3][1] < X[3][2])
    s.add(X[3][2] < X[3][3])
    s.add(X[3][3] < X[3][4])
    s.add(X[3][4] < X[3][5])
    
    # Row 5
    s.add(X[5][3] < X[5][4])
    s.add(X[5][4] < X[5][5])
    s.add(X[5][5] < X[5][6])
    s.add(X[5][6] < X[5][7])
    s.add(X[5][7] < X[5][8])
    
    # Row 7
    s.add(X[7][0] < X[7][1])
    s.add(X[7][1] < X[7][2])
    s.add(X[7][2] < X[7][3])
    s.add(X[7][3] < X[7][4])
    s.add(X[7][4] < X[7][5])

    # 7) Check satisfiability and extract the solution if it exists
    if s.check() == sat:
        model = s.model()
        result = [[model.evaluate(X[i][j]).as_long() for j in range(9)]
                  for i in range(9)]
        for row in result:
            print(row)
        
        # Return the bottom row as requested
        print("\nBottom row (answer):", result[8])
        return result[8]
    else:
        print("No solution exists")
        return None


sudoku_puzzle = [
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0]
]

solve_sudoku(sudoku_puzzle)
