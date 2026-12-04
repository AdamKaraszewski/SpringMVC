package com.example.controllers;

import com.example.dtos.MachineOnPageDTO;
import com.example.dtos.PageDTO;
import com.example.model.MachineType;
import com.example.services.MachineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MachineController {

    @Autowired
    private MachineService machineService;

    @RequestMapping("/machines")
    public String getMachines(@RequestParam(name = "name", defaultValue = "") String name,
                              @RequestParam(name = "page", defaultValue = "0") int page,
                              @RequestParam(name = "size", defaultValue = "5") int size,
                              @RequestParam(name = "type", defaultValue = "HARVESTER, SPRAYER, TRACTOR, UTILITY") List<MachineType> type,
                              Model model) {

        PageDTO<MachineOnPageDTO> resultPage = machineService.findMachinesByCriteria(name, type, page, size);

        model.addAttribute("isHarvesterFilterSelected", type.contains(MachineType.HARVESTER));
        model.addAttribute("isSprayerFilterSelected", type.contains(MachineType.SPRAYER));
        model.addAttribute("isTractorFilterSelected", type.contains(MachineType.TRACTOR));
        model.addAttribute("isUtilityFilterSelected", type.contains(MachineType.UTILITY));
        model.addAttribute("selectedPageSize", size);

        model.addAttribute("content", resultPage.getContent());


        model.addAttribute("indexOfFirstElement", resultPage.getIndexOfFirstElement());
        model.addAttribute("indexOfLastElement", resultPage.getIndexOfLastElement());
        model.addAttribute("totalElements", resultPage.getTotalElements());

        model.addAttribute("isFirstPage", resultPage.getIsFirstPage());
        model.addAttribute("prevPageLink",
                ViewUtility.getPrevPageLink("/machines?", resultPage.getIsFirstPage(), name, type, page, size));
        model.addAttribute("isLastPage", resultPage.getIsLastPage());
        model.addAttribute("nextPageLink",
                ViewUtility.getNextPageLink("/machines?", resultPage.getIsLastPage(), name, type, page, size));

        return "machineSearching";
    }
}
