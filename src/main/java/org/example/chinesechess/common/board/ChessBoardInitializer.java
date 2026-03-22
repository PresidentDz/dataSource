package org.example.chinesechess.common.board;

/**
 * Shared initial piece layout for the 9×10 board (client and server must stay in sync).
 */
public final class ChessBoardInitializer {

    private ChessBoardInitializer() {
    }

    public static void resetToInitialPosition(int[][] gameData) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 10; j++) {
                gameData[i][j] = 0;
            }
        }
        gameData[0][0] = 131;
        gameData[1][0] = 141;
        gameData[2][0] = 151;
        gameData[3][0] = 161;
        gameData[4][0] = 170;
        gameData[5][0] = 162;
        gameData[6][0] = 152;
        gameData[7][0] = 142;
        gameData[8][0] = 132;
        gameData[1][2] = 121;
        gameData[7][2] = 122;
        gameData[0][3] = 111;
        gameData[2][3] = 112;
        gameData[4][3] = 113;
        gameData[6][3] = 114;
        gameData[8][3] = 115;

        gameData[0][6] = 211;
        gameData[2][6] = 212;
        gameData[4][6] = 213;
        gameData[6][6] = 214;
        gameData[8][6] = 215;
        gameData[1][7] = 221;
        gameData[7][7] = 222;
        gameData[0][9] = 231;
        gameData[1][9] = 241;
        gameData[2][9] = 251;
        gameData[3][9] = 261;
        gameData[4][9] = 270;
        gameData[5][9] = 262;
        gameData[6][9] = 252;
        gameData[7][9] = 242;
        gameData[8][9] = 232;
    }
}
