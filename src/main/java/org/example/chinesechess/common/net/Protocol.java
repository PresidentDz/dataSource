package org.example.chinesechess.common.net;

/**
 * Wire message tokens (text lines split by {@link #SEP}).
 */
public final class Protocol {

    public static final String SEP = "\\|";

    public static final String LOGIN = "LOGIN";
    public static final String GAMETABLES = "GAMETABLES";
    public static final String UPATETABLES = "UPATETABLES";
    public static final String SELECT = "SELECT";
    public static final String SITRESULT = "SITRESULT";
    public static final String SITDOWN = "SITDOWN";
    public static final String MSG = "MSG";
    public static final String GAMESTART = "GAMESTART";
    public static final String UPDATEPOS = "UPDATEPOS";
    public static final String WIN = "WIN";
    public static final String GAMEEXIT = "GAMEEXIT";
    public static final String SETPOS = "SETPOS";
    public static final String GAMEOVER = "GAMEOVER";
    public static final String CLOSE = "CLOSE";

    /** Client login name that skips opening a network game (local AI table). */
    public static final String LOCAL_AI_LOGIN = "meachine";

    private Protocol() {
    }
}
