package com.examly.springapp.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Module;

@Service
public class ModuleServiceImpl implements ModuleService {

    @Override
    public Module addModule(Module module) {
        return module;
    }

    @Override
    public List<Module> getAllModules() {
        return List.of();
    }
}
