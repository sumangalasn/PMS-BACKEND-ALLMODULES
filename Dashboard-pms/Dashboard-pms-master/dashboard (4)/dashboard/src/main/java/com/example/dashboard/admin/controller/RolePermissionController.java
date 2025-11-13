package com.example.dashboard.admin.controller;

import com.example.dashboard.admin.dto.request.RolePermissionRequest;
import com.example.dashboard.admin.dto.response.RolePermissionResponse;
import com.example.dashboard.admin.service.RolePermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/role-permissions")
@RequiredArgsConstructor
public class RolePermissionController {

    private final RolePermissionService service;

    @PostMapping
    public ResponseEntity<RolePermissionResponse> createPermission(@RequestBody RolePermissionRequest request) {
        return ResponseEntity.ok(service.createPermission(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<RolePermissionResponse> updatePermission(@PathVariable Long id, @RequestBody RolePermissionRequest request) {
        return ResponseEntity.ok(service.updatePermission(id, request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RolePermissionResponse> getPermission(@PathVariable Long id) {
        return ResponseEntity.ok(service.getPermission(id));
    }

    @GetMapping
    public ResponseEntity<List<RolePermissionResponse>> getAllPermissions() {
        return ResponseEntity.ok(service.getAllPermissions());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePermission(@PathVariable Long id) {
        service.deletePermission(id);
        return ResponseEntity.noContent().build();
    }
}
