package com.tsoft.civilization.entity.nation;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class Nation implements HasName {

    private String name;
    private String leaderName;
    private List<String> adjective;
    private List<String> startBias;
}
