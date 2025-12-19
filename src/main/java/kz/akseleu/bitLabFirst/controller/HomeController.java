package kz.akseleu.bitLabFirst.controller;

import kz.akseleu.bitLabFirst.model.Item;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController {
    @GetMapping(value = "/")
    public String indexPage(Model module,
                            @RequestParam(name = "color", required = false) String ozu,
                            @RequestParam(name = "name", required = false) String name) {
        List<Item> list = new ArrayList<>();
        list.add(new Item(1L, "MacBookPro", "8BG RAM", 1199.00));
        list.add(new Item(2L, "MacBookPro", "16G RAM", 1499.00));
        list.add(new Item(3L, "MacBookPro", "1TB RAM", 1299.00));
        list.add(new Item(4L, "MacBookPro", "8BG RAM", 1199.00));
        list.add(new Item(5L, "MacBookAir", "8BG RAM", 999.00));
        list.add(new Item(6L, "MacBookPro", "8BG RAM", 1399.00));

        if (name == null) {
            module.addAttribute("items", list);
        } else {
            List<Item> result = list.stream()
                    .filter(e -> e.getName().equals(name))
                    .filter(e -> ozu == null || e.getDescription().contains(ozu))
                    .toList();
            module.addAttribute("items", result);
        }
        return "index";
    }

    @GetMapping(value = "/second")
    public String secondPage() {
        return "second";
    }
}
