package com.tpchbulkloader;

import com.jcraft.jsch.ChannelSftp;
import com.tpchbulkloader.config.Config;
import com.tpchbulkloader.sftp.SftpConnection;
import com.tpchbulkloader.sftp.SftpReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception{

        Logger logger = LoggerFactory.getLogger(SftpConnection.class);
        Config config = Config.getInstance();

        SftpConnection connection = new SftpConnection();
        String remotePath = config.getProperty("sftp.remote.path");

        try {
            connection.connect();
            SftpReader reader = new SftpReader(connection.getChannelSftp());

            List<ChannelSftp.LsEntry> files = reader.listFiles(remotePath);

            for (ChannelSftp.LsEntry file : files) {
                System.out.println(file.getFilename());
            }

            String fileName = files.get(7).getFilename();
            InputStream inputStream = reader.openFile(remotePath + "/" + fileName);
            System.out.println("Successfully opened file " + fileName);
            inputStream.close();

        } finally {
            connection.disconnect();
        }
    }
}