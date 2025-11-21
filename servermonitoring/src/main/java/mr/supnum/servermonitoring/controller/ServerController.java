package mr.supnum.servermonitoring.controller;

import mr.supnum.servermonitoring.model.Server;
import mr.supnum.servermonitoring.service.ServerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/servers")
public class ServerController {

    private final ServerService serverService;

    public ServerController(ServerService serverService) {
        this.serverService = serverService;
    }

    @PostMapping
    public ResponseEntity<Server> createServer(@RequestBody Map<String, String> request) {
        String name = request.get("name");
        return ResponseEntity.ok(serverService.createServer(name));
    }

    @GetMapping
    public ResponseEntity<List<Server>> getAllServers() {
        return ResponseEntity.ok(serverService.getAllServers());
    }

    @PatchMapping("/{id}/name")
    public ResponseEntity<Server> renameServer(@PathVariable Long id, @RequestBody Map<String, String> request) {
        String newName = request.get("name");
        return ResponseEntity.ok(serverService.renameServer(id, newName));
    }

    @GetMapping("/{id}/status")
    public ResponseEntity<Map<String, Object>> getStatus(@PathVariable Long id) {
        boolean status = serverService.getServerStatus(id);
        return ResponseEntity.ok(Map.of(
                "id", id,
                "running", status
        ));
    }

    @PostMapping("/{id}/start")
    public ResponseEntity<Server> startServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.startServer(id));
    }

    @PostMapping("/{id}/stop")
    public ResponseEntity<Server> stopServer(@PathVariable Long id) {
        return ResponseEntity.ok(serverService.stopServer(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServer(@PathVariable Long id) {
        serverService.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}
