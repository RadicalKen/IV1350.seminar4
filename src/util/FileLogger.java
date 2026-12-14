package util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Writes log messages to <code>log.txt</code>.
 * FileLogger
 */
public class FileLogger implements Logger
{
    private static final String LOG_FILE_NAME = "log.txt";
    private PrintWriter logWriter;

    /**
     * Creates a new file logger and opens <code>log.txt</code> for writing.
     */
    public FileLogger()
    {
        try
        {
            logWriter = new PrintWriter(new FileWriter(LOG_FILE_NAME, true), true);
        }
        catch (IOException ioe)
        {
            System.err.println("Unable to initialize log file: " + ioe.getMessage());
        }
    }

    /**
     * This prints the message to the log.
     * 
     * @param message The message that is to be logged.
     */
    @Override
    public void log(String message)
    {
        logWriter.println(message);
    }
}
