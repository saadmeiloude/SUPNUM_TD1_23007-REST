package mr.supnum.servermonitoring.service;

import mr.supnum.servermonitoring.model.Server;

import java.util.List;

public interface ServerService {

    Server createServer(String name);

    List<Server> getAllServers();

    Server renameServer(Long id, String newName);

    boolean getServerStatus(Long id);

    Server startServer(Long id);

    Server stopServer(Long id);

    void deleteServer(Long id);
}
