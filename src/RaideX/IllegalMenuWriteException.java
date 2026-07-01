package RaideX;

public class IllegalMenuWriteException extends Exception {
    private int writingWindow;
    IllegalMenuWriteException(int writingWin) {
        writingWindow = writingWin;
    }

    public String toString() {
        return "IllegalMenuWriteException[" + writingWindow + "]";
    }
}
