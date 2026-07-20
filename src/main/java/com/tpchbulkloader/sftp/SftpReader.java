package com.tpchbulkloader.sftp;

import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.SftpException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.InputStream;
import java.util.List;
import java.util.Vector;

public class SftpReader {
    private static final Logger logger =
            LoggerFactory.getLogger(SftpReader.class);

    private final ChannelSftp channelSftp;

    public SftpReader(ChannelSftp channelSftp) {
        this.channelSftp = channelSftp;
    };

    @SuppressWarnings("unchecked")
    public List<ChannelSftp.LsEntry> listFiles(String remoteDirectory){
        try{
            logger.info("listFiles files in '{}'.", remoteDirectory);

            Vector<ChannelSftp.LsEntry> entries = channelSftp.ls(remoteDirectory);

            logger.info("Found {} entries.", entries.size());
            return entries;
        } catch (SftpException err){
            logger.error("Failed to list files in '{}'.", remoteDirectory, err);
            throw new RuntimeException(
                    "Unable to list remote directory '" + remoteDirectory + "': " + err);
        }
    }

    public InputStream openFile(String remoteFile){
        try {
            logger.info("open file in '{}'.", remoteFile);
            return channelSftp.get(remoteFile);

        } catch (SftpException err){
            logger.error("Failed to open file '{}'.", remoteFile, err);
            throw new RuntimeException(
                    "Unable to open remote file: " + remoteFile,
                    err);
        }
    }

}
