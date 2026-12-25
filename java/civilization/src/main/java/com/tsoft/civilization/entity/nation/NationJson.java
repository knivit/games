package com.tsoft.civilization.entity.nation;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;

import java.util.List;

@Data
public class NationJson implements HasName {

    private String name;
    private String leaderName;
    private List<String> adjective;
    private List<String> startBias;
    private String preferredVictoryType;
    private String neutralHello;
    private String hateHello;
    private String tradeRequest;
    private byte[] outerColor;
    private byte[] innerColor;
    private String favoredReligion;
    private String uniqueName;
    private List<String> uniques;
    private List<String> cities;
    private List<String> spyNames;
}
