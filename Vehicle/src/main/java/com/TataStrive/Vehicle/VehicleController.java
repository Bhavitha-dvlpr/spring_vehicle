package com.TataStrive.Vehicle;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehis")
public class VehicleController {

    @Autowired
    VehicleRepository vehicleRepository;

    //fetch all details
    @GetMapping
    public List<Vehicle> getalldet(){
        return vehicleRepository.findAll();
    }

    //inserting
    @PostMapping
    public Vehicle insertvehi(@RequestBody Vehicle vobj){
        return vehicleRepository.save(vobj);
    }

    //fetch by id
    @GetMapping("{id}")
    public Vehicle fetchbyid(@PathVariable Integer id){
        return vehicleRepository.findById(id).orElse(null);
    }

    //update based on id
    @PutMapping("{id}")
    public Vehicle updateid(@PathVariable Integer id,@RequestBody Vehicle vo){
        Vehicle vobje = vehicleRepository.findById(id).orElse(null);
        vobje.setVtype(vo.getVtype());
        vobje.setVname(vo.getVname());
        vobje.setVcolor(vo.getVcolor());
        vobje.setVmodelnum(vo.getVmodelnum());
        vobje.setPrice(vo.getPrice());

        return vehicleRepository.save(vobje);
    }

    //delete based on id
    @DeleteMapping("{id}")
    public Vehicle delall(@PathVariable Integer id){
         Vehicle v = vehicleRepository.findById(id).orElse(null);
         if (v!=null){
             vehicleRepository.delete(v);
         }
         return v;
    }

}
