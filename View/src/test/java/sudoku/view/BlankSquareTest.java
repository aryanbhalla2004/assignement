package sudoku.view;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import sudoku.model.models.SudokuBoard;
import sudoku.model.solver.BacktrackingSudokuSolver;

public class BlankSquareTest {

    // Builds a fully solved board, so every cell starts filled.
    private SudokuBoard createSolvedBoard() throws Exception {
        SudokuBoard board = new SudokuBoard(new BacktrackingSudokuSolver());
        board.solveGame();
        return board;
    }

    // Counts cells with value 0, which is how the game marks an empty cell.
    private int countEmptyCells(SudokuBoard board) {
        int count = 0;
        for (int x = 0; x < 9; x++) {
            for (int y = 0; y < 9; y++) {
                if (board.getField(x, y).getValue() == 0) {
                    count++;
                }
            }
        }

        return count;
    }

    @Test
    void solvedBoardStartsWithNoEmptyCells() throws Exception {
        SudokuBoard board = createSolvedBoard();
        assertEquals(0, countEmptyCells(board));
    }

    @Test
    void easyClears30Cells() throws Exception {
        SudokuBoard board = createSolvedBoard();
        DifficultyEnum.EASY.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(30, countEmptyCells(board));
    }

    @Test
    void mediumClears50Cells() throws Exception {
        SudokuBoard board = createSolvedBoard();
        DifficultyEnum.MEDIUM.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(50, countEmptyCells(board));
    }

    @Test
    void hardClears70Cells() throws Exception {
        SudokuBoard board = createSolvedBoard();
        DifficultyEnum.HARD.clearSudokuFieldsFromSudokuBoardBasedOnDifficulty(board);

        assertEquals(70, countEmptyCells(board));
    }
}
