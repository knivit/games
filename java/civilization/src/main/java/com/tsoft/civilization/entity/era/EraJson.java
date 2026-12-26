package com.tsoft.civilization.entity.era;

import com.tsoft.civilization.entity.HasName;
import lombok.Data;
import lombok.experimental.Accessors;

@Data
@Accessors(chain = true)
public class EraJson implements HasName {

    private String name;
    private Integer researchAgreementCost;
    private Integer startingSettlerCount;
    private Integer startingWorkerCount;
    private Integer startingMilitaryUnitCount;
    private String startingMilitaryUnit;
    private Integer settlerPopulation;
    private Integer baseUnitBuyCost;
    private Integer embarkDefense;
    private Integer startPercent;
    private String citySound;
    private byte[] iconRGB;
}
