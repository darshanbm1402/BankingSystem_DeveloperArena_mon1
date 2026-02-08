package com.bank.util;

import java.io.File;
import java.io.IOException;
import java.lang.System.Logger;
import java.util.logging.*;

public class LoggerUtil {

    private static final Logger LOGGER = Logger.getLogger("BankingSystem");

    static {
        try {
            File logDir = new File("logs");
            if (!logDir.exists()) {
                logDir.mkdirs();
            }

            Handler fileHandler = new FileHandler("logs/banking.log", true);
            fileHandler.setFormatter(new SimpleFormatter());

            LOGGER.addHandler(fileHandler);
            LOGGER.setUseParentHandlers(false);

        } catch (IOException e) {
            System.err.println("Logging setup failed: " + e.getMessage());
        }
    }

    private LoggerUtil() {}

    public static Logger getLogger() {
        return LOGGER;
    }
}
