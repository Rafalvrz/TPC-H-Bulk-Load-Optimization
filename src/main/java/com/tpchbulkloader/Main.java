package com.tpchbulkloader;

import com.tpchbulkloader.sftp.SftpConnection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    public static void main(String[] args) {

        Logger logger = LoggerFactory.getLogger(SftpConnection.class);
        SftpConnection sftpConnection = new SftpConnection();
        try {
            sftpConnection.connect();
            logger.info("Connected to SFTP server");
        } finally {
            sftpConnection.disconnect();
            logger.info("Disconnected from SFTP server");
        }
    }
}