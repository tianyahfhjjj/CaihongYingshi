package com.fongmi.android.tv.ui;

import com.fongmi.android.tv.bean.Class;
import com.fongmi.android.tv.bean.Result;
import com.fongmi.android.tv.bean.Vod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 内置合法免费片源：Internet Archive 公版/经典老片精选（35 部，逐个实测 mp4 直链可达）。
 * 首次打开无需导入接口即有内容；导入接口后改用用户接口。播放走 archive.org 直链。
 */
public class BuiltinCatalog {

    public static final String PREFIX = "builtin_";

    private static class Item {
        private final String name;
        private final String identifier;
        private final String year;
        private final String url;

        Item(String name, String identifier, String year, String url) {
            this.name = name;
            this.identifier = identifier;
            this.year = year;
            this.url = url;
        }

        String name() { return name; }
        String identifier() { return identifier; }
        String year() { return year; }
        String url() { return url; }
    }

    private static final List<Item> MOVIE = List.of(
            new Item("神女", "the.-goddess.-1934", "1934", "https://archive.org/download/the.-goddess.-1934/The%20Goddess%20%281934%29/mp4/The.Goddess.1934.ia.mp4"),
            new Item("马路天使", "MaluTianshiVOSEYuanMuzhi1937", "1937", "https://archive.org/download/MaluTianshiVOSEYuanMuzhi1937/Malu%20Tianshi%20%28VOSE%20Yuan%20Muzhi%2C%201937%29.mp4"),
            new Item("小城之春", "spring-in-a-small-town-chn", "1948", "https://archive.org/download/spring-in-a-small-town-chn/Spring%20in%20a%20Small%20Town%20%281948%29%20GBR%20BFI%20PAL%20DVD.mp4"),
            new Item("乌鸦与麻雀", "crows-and-sparrows-chn", "1949", "https://archive.org/download/crows-and-sparrows-chn/Crows%20and%20Sparrows%20%281949%29%20CHN%20Disk%20Kino%20Bluray.mp4"),
            new Item("His Girl Friday", "his_girl_friday", "1940", "https://archive.org/download/his_girl_friday/his_girl_friday_512kb.mp4"),
            new Item("House on Haunted Hill", "house_on_haunted_hill_ipod", "1959", "https://archive.org/download/house_on_haunted_hill_ipod/house_on_haunted_hill_512kb.mp4"),
            new Item("Jungle Book", "JungleBook", "1942", "https://archive.org/download/JungleBook/Jungle_Book_512kb.mp4"),
            new Item("Charlie Chaplin Festival", "charlie_chaplin_film_fest", "1938", "https://archive.org/download/charlie_chaplin_film_fest/charlie_chaplin_film_fest_512kb.mp4"),
            new Item("The Pied Piper of Hamelin", "The_Pied_Piper_of_Hamelin", "1957", "https://archive.org/download/The_Pied_Piper_of_Hamelin/pied_512kb.mp4"),
            new Item("Utopia", "utopia", "1951", "https://archive.org/download/utopia/Utopia.mp4")
    );

    private static final List<Item> TV = List.of(
            new Item("Bonanza", "Bonanza_pd", "1959", "https://archive.org/download/Bonanza_pd/BonanzaS02e07.mp4"),
            new Item("Sherlock Holmes", "SherlockHolmes1954", "1954", "https://archive.org/download/SherlockHolmes1954/Sherlock%20Holmes%2031%20The%20Case%20Of%20The%20Exhumed%20Client.mp4"),
            new Item("The Lone Ranger", "enter_the_lone_ranger", "1949", "https://archive.org/download/enter_the_lone_ranger/enter_the_lone_ranger_512kb.mp4"),
            new Item("Bonanza: The Trail Gang", "Bonanza_-_The_Trail_Gang", "", "https://archive.org/download/Bonanza_-_The_Trail_Gang/Bonanza_-_The_Trail_Gang_512kb.mp4"),
            new Item("The Lone Ranger TV", "theloneranger_201705", "1949", "https://archive.org/download/theloneranger_201705/s01e13_finderskeepers.mp4")
    );

    private static final List<Item> ANIME = List.of(
            new Item("铁扇公主", "tieshangongzhu", "1941", "https://archive.org/download/tieshangongzhu/%E3%80%901080p%E3%80%91%E9%93%81%E6%89%87%E5%85%AC%E4%B8%BB%281941%29%20_%20%E4%B8%AD%E5%9B%BD%E7%AC%AC%E4%B8%80%E9%83%A8%E9%95%BF%E7%AF%87%E6%9C%89%E5%A3%B0%E5%8A%A8%E7%94%BB%E7%89%87.ia.mp4"),
            new Item("Popeye for President", "Popeye_forPresident", "1956", "https://archive.org/download/Popeye_forPresident/Popeye_forPresident_512kb.mp4"),
            new Item("Patriotic Popeye", "popeye_patriotic_popeye", "1957", "https://archive.org/download/popeye_patriotic_popeye/popeye_patriotic_popeye_512kb.mp4"),
            new Item("Superman", "superman_1941", "1941", "https://archive.org/download/superman_1941/superman_1941_512kb.mp4"),
            new Item("Spree Lunch", "spree_lunch", "1957", "https://archive.org/download/spree_lunch/spree_lunch_512kb.mp4"),
            new Item("Flip the Frog", "FLIP_FROG-FIDDLESTICKS", "1930", "https://archive.org/download/FLIP_FROG-FIDDLESTICKS/FLIP_FROG-FIDDLESTICKS_256k.mp4"),
            new Item("Private Eye Popeye", "popeye_private_eye_popeye", "1954", "https://archive.org/download/popeye_private_eye_popeye/popeye_private_eye_popeye_512kb.mp4"),
            new Item("Shuteye Popeye", "popeye_shuteye_popeye", "1952", "https://archive.org/download/popeye_shuteye_popeye/popeye_shuteye_popeye_512kb.mp4")
    );

    private static final List<Item> DOC = List.of(
            new Item("About Bananas", "AboutBan1935", "1935", "https://archive.org/download/AboutBan1935/AboutBan1935_512kb.mp4"),
            new Item("上海风光", "scenes-of-shanghai-1938", "1938", "https://archive.org/download/scenes-of-shanghai-1938/Scenes%20of%20Shanghai%20%281938%29.ia.mp4"),
            new Item("Doctor in Industry", "Doctorin1946", "1946", "https://archive.org/download/Doctorin1946/Doctorin1946_512kb.mp4"),
            new Item("From the Ground Up", "FromtheG1954", "1954", "https://archive.org/download/FromtheG1954/FromtheG1954_512kb.mp4"),
            new Item("Sleep for Health", "Sleepfor1950", "1950", "https://archive.org/download/Sleepfor1950/Sleepfor1950_512kb.mp4"),
            new Item("Automotive Service", "Automoti1940", "1940", "https://archive.org/download/Automoti1940/Automoti1940_512kb.mp4")
    );

    private static final List<Item> SHORT = List.of(
            new Item("红侠", "red-heroine-1929", "1929", "https://archive.org/download/red-heroine-1929/Red%20Heroine%20%281929%29.mp4"),
            new Item("The Pawnshop", "CC_1916_10_02_ThePawnshop", "1916", "https://archive.org/download/CC_1916_10_02_ThePawnshop/CC_1916_10_02_ThePawnshop_512kb.mp4"),
            new Item("The Count", "CC_1916_09_04_TheCount", "1916", "https://archive.org/download/CC_1916_09_04_TheCount/CC_1916_09_04_TheCount_512kb.mp4"),
            new Item("The Rink", "CC_1916_12_04_TheRink", "1916", "https://archive.org/download/CC_1916_12_04_TheRink/CC_1916_12_04_TheRink_512kb.mp4"),
            new Item("The Floorwalker", "CC_1916_05_15_TheFloorwalker", "1916", "https://archive.org/download/CC_1916_05_15_TheFloorwalker/CC_1916_05_15_TheFloorwalker_512kb.mp4"),
            new Item("West of Hot Dog", "westofhotdog", "1924", "https://archive.org/download/westofhotdog/WestOfHotDog_512kb.mp4")
    );

    private static final Map<String, List<Item>> CATEGORIES = new LinkedHashMap<>();

    static {
        CATEGORIES.put(PREFIX + "movie", MOVIE);
        CATEGORIES.put(PREFIX + "tv", TV);
        CATEGORIES.put(PREFIX + "anime", ANIME);
        CATEGORIES.put(PREFIX + "doc", DOC);
        CATEGORIES.put(PREFIX + "short", SHORT);
    }

    public static boolean isBuiltin(String typeId) {
        return typeId != null && CATEGORIES.containsKey(typeId);
    }

    private static Vod toVod(Item item) {
        Vod vod = new Vod();
        vod.setId(item.url());
        vod.setName(item.name());
        vod.setPic("https://archive.org/services/img/" + item.identifier());
        vod.setRemarks(item.year().isEmpty() ? "公版" : item.year() + " · 公版");
        return vod;
    }

    private static List<Vod> toVods(List<Item> items) {
        List<Vod> list = new ArrayList<>();
        for (Item item : items) list.add(toVod(item));
        return list;
    }

    /** 推荐：中文经典排前面，其余混合。 */
    public static List<Vod> recommended() {
        List<String> front = Arrays.asList("神女", "铁扇公主", "马路天使", "小城之春", "乌鸦与麻雀", "红侠", "上海风光");
        List<Item> all = new ArrayList<>();
        for (List<Item> items : CATEGORIES.values()) all.addAll(items);
        List<Item> ordered = new ArrayList<>();
        for (String name : front) for (Item item : all) if (item.name().equals(name) && !ordered.contains(item)) ordered.add(item);
        for (Item item : all) if (!ordered.contains(item)) ordered.add(item);
        return toVods(ordered);
    }

    public static Result result() {
        Result result = new Result();
        List<Class> types = new ArrayList<>();
        String[][] names = {{"movie", "电影"}, {"tv", "电视剧"}, {"anime", "动画"}, {"doc", "纪录片"}, {"short", "短片"}};
        for (String[] pair : names) {
            Class type = new Class();
            type.setTypeId(PREFIX + pair[0]);
            type.setTypeName(pair[1]);
            types.add(type);
        }
        result.setTypes(types);
        result.setList(recommended());
        return result;
    }

    public static Result categoryResult(String typeId) {
        Result result = new Result();
        result.setList(toVods(CATEGORIES.getOrDefault(typeId, List.of())));
        return result;
    }
}
