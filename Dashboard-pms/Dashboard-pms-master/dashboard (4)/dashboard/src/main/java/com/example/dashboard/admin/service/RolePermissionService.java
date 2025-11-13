package com.example.dashboard.admin.service;

import com.example.dashboard.admin.dto.request.RolePermissionRequest;
import com.example.dashboard.admin.dto.response.RolePermissionResponse;
import com.example.dashboard.admin.entity.RolePermission;
import com.example.dashboard.admin.repository.RolePermissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RolePermissionService {

    private final RolePermissionRepository repository;

    // ✅ CREATE
    public RolePermissionResponse createPermission(RolePermissionRequest request) {
        RolePermission permission = RolePermission.builder()
                .roleName(request.getRoleName())
                .moduleName(request.getModuleName())
                .canAdd(request.getCanAdd())
                .canView(request.getCanView())
                .canUpdate(request.getCanUpdate())
                .canDelete(request.getCanDelete())
                .build();

        repository.save(permission);
        return mapToResponse(permission);
    }

    // ✅ UPDATE
    public RolePermissionResponse updatePermission(Long id, RolePermissionRequest request) {
        RolePermission permission = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Permission not found with id: " + id));

        permission.setRoleName(request.getRoleName());
        permission.setModuleName(request.getModuleName());
        permission.setCanAdd(request.getCanAdd());
        permission.setCanView(request.getCanView());
        permission.setCanUpdate(request.getCanUpdate());
        permission.setCanDelete(request.getCanDelete());

        repository.save(permission);
        return mapToResponse(permission);
    }

    // ✅ GET BY ID
    public RolePermissionResponse getPermission(Long id) {
        RolePermission permission = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Permission not found with id: " + id));
        return mapToResponse(permission);
    }

    // ✅ GET ALL
    public List<RolePermissionResponse> getAllPermissions() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // ✅ DELETE
    public void deletePermission(Long id) {
        repository.deleteById(id);
    }

    // ✅ ENTITY → DTO Mapper
    private RolePermissionResponse mapToResponse(RolePermission permission) {
        return RolePermissionResponse.builder()
                .id(permission.getId())
                .roleName(permission.getRoleName())
                .moduleName(permission.getModuleName())
                .canAdd(permission.getCanAdd())
                .canView(permission.getCanView())
                .canUpdate(permission.getCanUpdate())
                .canDelete(permission.getCanDelete())
                .build();
    }
}
