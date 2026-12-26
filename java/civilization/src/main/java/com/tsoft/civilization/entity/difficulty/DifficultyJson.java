package com.tsoft.civilization.entity.difficulty;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

@Data
@Accessors(chain = true)
public class DifficultyJson {

    private String name;
    private Integer baseHappiness;
    private Integer extraHappinessPerLuxury;
    private Double researchCostModifier;
    private Double unitCostModifier;
    private Integer unitSupplyBase;
    private Integer unitSupplyPerCity;
    private Double buildingCostModifier;
    private Double policyCostModifier;
    private Double unhappinessModifier;
    private Double barbarianBonus;
    private Integer barbarianSpawnDelay;
    private List<String> playerBonusStartingUnits;
    private String aiDifficultyLevel;
    private Double aiCityGrowthModifier;
    private Double aiUnitCostModifier;
    private Double aiBuildingCostModifier;
    private Double aiWonderCostModifier;
    private Double aiBuildingMaintenanceModifier;
    private Double aiUnitMaintenanceModifier;
    private Double aiUnitSupplyModifier;
    private List<String> aiFreeTechs;
    private List<String> aiMajorCivBonusStartingUnits;
    private List<String> aiCityStateBonusStartingUnits;
    private Double aiUnhappinessModifier;
    private Boolean aisExchangeTechs;
    private Integer turnBarbariansCanEnterPlayerTiles;
    private Integer clearBarbarianCampReward;
}
