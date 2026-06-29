package com.tpchbulkloader.sftp;

import com.tpchbulkloader.config.Config;
import com.jcraft.jsch.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Manages the SFTP connection to the remote server.
 *
 * <p>This class is responsible for establishing, providing access to,
 * and closing the SFTP connection.</p>
 *
 */
public final class SftpConnection {

    private static final Logger logger = LoggerFactory.getLogger(SftpConnection.class);

    /**
     * The SSH channel opened from the session.
     */
    private Session session;
    /**
     * The generic SSH channel opened from the session.
     *
     */
    private Channel channel;
    /**
     * The SFTP channel used to perform file operations.
     *
     */
    private ChannelSftp channelSftp;
    /**
     * The application configuration
     *
     */
    private final Config config = Config.getInstance();

    /**
     * Establishes the SFTP connection.
     *
     */
    public void connect() {
        try {
            String host = config.getProperty("sftp.host");
            String username = config.getProperty("sftp.username");
            String password = config.getProperty("sftp.password");
            int port = Integer.parseInt(config.getProperty("sftp.port"));

            JSch jsch = new JSch();

            session =  jsch.getSession(username,host,port);
            session.setPassword(password);
            session.setConfig("StrictHostKeyChecking", "no");
            session.connect();

            channel = session.openChannel("sftp");
            channel.connect();

            channelSftp = (ChannelSftp) channel;

        } catch (JSchException | NumberFormatException e) {
            logger.error("Failed to establish the SFTP connection.", e);
            throw new RuntimeException("Unable to connect to the SFTP server.", e);
        }

    }

    /**
     * Closes the SFTP connection and releases all resourses.
     *
     */
    public void disconnect() {
        if (channelSftp != null){
            channelSftp.disconnect();
            logger.info("SFTP connection is closed.");
        }

        if(channel != null){
            channel.disconnect();
            logger.info("SSH channel disconnected.");
        }

        if(session != null){
            session.disconnect();
            logger.info("SSH session disconnected.");
        }
    }

    /**
     * Returns the active SFTP channel.
     * <p>
     * @return the active {@code channelSftp}
     *
     */
    public ChannelSftp getChannelSftp() {
        return channelSftp;
    }

}
