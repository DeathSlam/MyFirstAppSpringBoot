package ru.tylyakov.MyFirstTestAppSpringBoot.Lab1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class Lab1Controller {
    private final List<String> myList = new ArrayList<>();

    @GetMapping("/update-array")
    public void
    updateArray(@RequestParam("s") String text){
        myList.add(text);
    }

    @GetMapping("/show-array")
    public List<String>
    showArray(){
        return myList;
    }

    private final HashMap<Integer, String> myMap = new HashMap<>();

    @GetMapping("/update-map")
    public void
    updateMap(
            @RequestParam("i") Integer i,
            @RequestParam("s") String text)
    {
        myMap.put(i,text);
    }

    @GetMapping("/show-map")
    public Map<Integer, String> showMap(){
        return myMap;
    }

    @GetMapping("/show-all-lenght")
    public String showLenght(){
        return String.format("Количество элементов в HashMap: %d\n Количество элементов в ArrayList: %d", myList.size(), myMap.size());
    }
}
