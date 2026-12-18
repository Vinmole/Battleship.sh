import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int[][] plr = new int[10][10];
        int[][] com = new int[10][10];

        // Computer ship placement
        for (int i = 0; i < 3; i++) {
            int x, y, dx, dy, dirc;

            do {
                x = random.nextInt(10);
                y = random.nextInt(10);
                dirc = random.nextInt(4);

                dx = 0;
                dy = 0;

                if (dirc == 0) dy = 1;
                if (dirc == 1) dy = -1;
                if (dirc == 2) dx = -1;
                if (dirc == 3) dx = 1;

            } while (!IsValid(com, x, y, 3, dx, dy));

            vector(com, x, y, 3, dx, dy);
        }
        for (int i = 0; i < 3; i++) {
            System.out.println("\nPlace your ship " + (i + 1));
            System.out.println("Direction: 1-RIGHT, 2-LEFT, 3-UP, 4-DOWN");

            int x, y, dx, dy, d;

            do {
                System.out.print("Enter row (0-9): ");
                x = scanner.nextInt();

                System.out.print("Enter column (0-9): ");
                y = scanner.nextInt();

                System.out.print("Enter direction: ");
                d = scanner.nextInt();

                dx = 0;
                dy = 0;

                if (d == 1) dy = 1;
                if (d == 2) dy = -1;
                if (d == 3) dx = -1;
                if (d == 4) dx = 1;

                if (d < 1 || d > 4 ||
                        !IsValid(plr, x, y, 3, dx, dy)) {
                    System.out.println("Invalid position try again pls ");
                }

            } while (d < 1 || d > 4 ||
                    !IsValid(plr, x, y, 3, dx, dy));

            vector(plr, x, y, 3, dx, dy);
            System.out.println("\nYOUR FIELD:");
            printOwnF(plr, new int[10][10]);
        }

        int[][] playerShots = new int[10][10];
        int[][] computerShots = new int[10][10];

        boolean playerTurn = true;

        while (true) {

            if (playerTurn) {
                System.out.println("\nYOUR SHOT!");

                printField(playerShots);

                int row, column;

                do {
                    System.out.print("Enter row (0-9): ");
                    row = scanner.nextInt();

                    System.out.print("Enter column (0-9): ");
                    column = scanner.nextInt();

                    if (row < 0 || row >= 10 ||
                            column < 0 || column >= 10 ||
                            playerShots[row][column] != 0) {
                        System.out.println("Invalid shot try again pls");
                    }

                } while (row < 0 || row >= 10||
                        column < 0 || column >= 10 ||
                        playerShots[row][column] != 0);

                if (com[row][column] == 1) {
                    System.out.println("Hit!");
                    playerShots[row][column] = 2;
                    com[row][column] = 0;
                } else {
                    System.out.println("Miss.");
                    playerShots[row][column] = -1;
                }

                if (countSh(com) == 0) {
                    System.out.println("\nYOU WIN!");
                    break;
                }

            } else {
                System.out.println("\nCOMPUTER'S SHOT!");

                int row, column;

                do {
                    row = random.nextInt(10);
                    column = random.nextInt(10);
                } while (computerShots[row][column] != 0);

                System.out.println("Computer shoots: row " +
                        row + " column " + column);

                if (plr[row][column] == 1) {
                    System.out.println("Hit!");
                    computerShots[row][column] = 2;
                    plr[row][column] = 0;
                } else {
                    System.out.println("Miss.");
                    computerShots[row][column] = -1;
                }

                // Show player's field after computer's shot
                System.out.println("\nYOUR FIELD:");
                printOwnF(plr, computerShots);

                if (countSh(plr) == 0) {
                    System.out.println("\nCOMPUTER WINS!");
                    break;
                }
            }

            playerTurn = !playerTurn;
        }

        scanner.close();
    }
    public static boolean IsValid(int[][] field, int x, int y,
                                  int length, int dx, int dy) {
        for (int i = 0; i < length; i++) {
            int NewX = x + i * dx;
            int NewY = y + i * dy;

            if (NewX < 0 || NewX >= 10 ||
                    NewY < 0 || NewY >= 10) {
                return false;
            }

            if (field[NewX][NewY] != 0) {
                return false;
            }
        }

        return true;
    }
    public static void vector(int[][] field, int x, int y,
                              int length, int dx, int dy) {
        for (int i = 0; i < length; i++) {
            int NewX = x + i * dx;
            int NewY = y + i * dy;

            field[NewX][NewY] = 1;
        }
    }
    public static int countSh(int[][] field) {
        int count = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                if (field[i][j] == 1) {
                    count++;
                }
            }
        }

        return count;
    }
    public static void printField(int[][] field) {
        System.out.print("  ");

        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");

            for (int j = 0; j < 10; j++) {
                if (field[i][j] == 2) {
                    System.out.print("X ");
                } else if (field[i][j] == -1) {
                    System.out.print("o ");
                } else {
                    System.out.print("~ ");
                }
            }

            System.out.println();
        }
    }


    public static void printOwnF(int[][] field, int[][] shots) {
        System.out.print("  ");

        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");
        }

        System.out.println();

        for (int i = 0; i < 10; i++) {
            System.out.print(i + " ");

            for (int j = 0; j < 10; j++) {
                if (shots[i][j] == 2) {
                    System.out.print("X ");
                } else if (shots[i][j] == -1) {
                    System.out.print("o ");
                } else if (field[i][j] == 1) {
                    System.out.print("S ");
                } else {
                    System.out.print("~ ");
                }
            }

            System.out.println();
        }
    }
}
