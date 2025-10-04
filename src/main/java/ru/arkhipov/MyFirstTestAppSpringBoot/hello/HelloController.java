package ru.arkhipov.MyFirstTestAppSpringBoot.hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return String.format("Hello %s!", name);
    }

    private ArrayList<String> myArrayList;
    boolean arrayListWasCalled = false;

    private HashMap<Integer, String> myHashMap;
    boolean hashMapWasUpdated = false;

    @GetMapping("/update-array")
    public void updateArrayList(@RequestParam(value = "s") String s) {
        if (myArrayList != null) myArrayList.add(s);
        else myArrayList = new ArrayList<>();
    }

    @GetMapping("/show-array")
    public String showArrayList() {
        StringBuilder stringBuilder = new StringBuilder();
        if (myArrayList != null)
            for (String i: myArrayList) {
                stringBuilder.append(i);
                stringBuilder.append('\n');
            }
        return stringBuilder.toString();
    }

    @GetMapping("/update-map")
    public void updateHashMap(@RequestParam(value = "s") String s) {
        if (myHashMap == null) myHashMap = new HashMap<>();
        else myHashMap.put(myHashMap.size(), s);
    }

    @GetMapping("/show-map")
    public String showHashMap() {
        StringBuilder stringBuilder = new StringBuilder();
        if (myHashMap != null)
            for (int i = 0; i < myHashMap.size(); i++) {
                stringBuilder.append(i);
                stringBuilder.append(": ");
                stringBuilder.append(myHashMap.get(i));
                stringBuilder.append('\n');
            }

        return stringBuilder.toString();
    }

    @GetMapping("/show-all-lenght")
    public String showAllLenght() {
        if (myHashMap != null && myArrayList != null) return myArrayList.size() + ", " + myHashMap.size();
        return "";
    }
}
