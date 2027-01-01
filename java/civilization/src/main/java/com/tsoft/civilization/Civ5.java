package com.tsoft.civilization;

import com.tsoft.civilization.action.ActionResult;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGenerator;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGeneratorCatalog;
import com.tsoft.civilization.entity.tilemapgenerator.TileMapGeneratorOptions;
import com.tsoft.civilization.entity.world.World;
import com.tsoft.civilization.entity.worldsize.WorldSize;
import com.tsoft.civilization.entity.worldsize.WorldSizeCatalog;
import com.tsoft.civilization.entity.worldyear.WorldYear;
import com.tsoft.civilization.entity.game.Game;
import com.tsoft.civilization.utils.random.RandomGenerator;

import java.util.HashSet;
import java.util.Set;

import static com.tsoft.civilization.entity.game.action.LoopGameAction.loopGame;
import static com.tsoft.civilization.entity.world.action.CreateWorldAction.createWorld;
import static com.tsoft.civilization.entity.game.action.CreateGameAction.createGame;

public class Civ5 {

    public static void main(String[] args) {
        run(args);
    }

    public static Game run(String args) {
        return run(args == null ? null : args.split(" "));
    }

    private static Game run(String[] args) {
        long seed = 42L;
        int width = 32;
        int height = 32;
        int year = -5000;
        String textMapFile = null;
        String tileMapGeneratorName = "TextMapGenerator";
        Set<String> nations = new HashSet<>();
        int civilizationCount = 8;

        if (args != null) {
            int n = 0;
            while (n < args.length) {
                String arg = args[n ++];

                if ("-r".equals(arg) || "--random-seed".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    seed = Long.parseLong(args[n ++]);
                } else if ("-s".equals(arg) || "--world-size".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    WorldSize worldSize = WorldSizeCatalog.getByName(args[n ++]);
                    width = worldSize.getWidth();
                    height = worldSize.getHeight();
                } else if ("-w".equals(arg) || "--width".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    width = Integer.parseInt(args[n ++]);
                } else if ("-h".equals(arg) || "--height".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    height = Integer.parseInt(args[n ++]);
                } else if ("-y".equals(arg) || "--year".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    year = Integer.parseInt(args[n ++]);
                } else if ("-m".equals(arg) || "--tile-map-generator".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    tileMapGeneratorName = args[n ++];
                } else if ("-f".equals(arg) || "--text-map-file".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    textMapFile = args[n ++];
                } else if ("-c".equals(arg) || "--civilization-count".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    civilizationCount = Integer.parseInt(args[n ++]);
                } else if ("-n".equals(arg) || "--nation".equals(arg)) {
                    if (n >= args.length) {
                        usage();
                    }
                    nations.add(args[n ++]);
                } else {
                    usage();
                }
            }
        }

        WorldYear worldYear = new WorldYear()
            .setYear(year);

        TileMapGenerator tileMapGenerator = TileMapGeneratorCatalog.getByName(tileMapGeneratorName);

        TileMapGeneratorOptions tileMapGeneratorOptions = new TileMapGeneratorOptions()
            .setWidth(width)
            .setHeight(height)
            .setTextMapFileName(textMapFile);

        return run(seed, worldYear, tileMapGenerator, tileMapGeneratorOptions, civilizationCount, nations);
    }

    private static Game run(long seed, WorldYear worldYear,
                            TileMapGenerator tileMapGenerator, TileMapGeneratorOptions tileMapGeneratorOptions,
                            int civilizationCount, Set<String> nations) {
        // Create Randomness
        RandomGenerator.RND = new RandomGenerator(seed);

        // Create World
        ActionResult<World> createWorldResult = createWorld(worldYear, tileMapGenerator, tileMapGeneratorOptions);
        if (createWorldResult.isFailed()) {
            throw new IllegalStateException(createWorldResult.getMsg());
        }
        World world = createWorldResult.getRes();

        // Create Game
        ActionResult<Game> createGameResult = createGame(world, civilizationCount, nations);
        if (createWorldResult.isFailed()) {
            throw new IllegalStateException(createGameResult.getMsg());
        }
        Game game = createGameResult.getRes();

        // Start game loop
        ActionResult<?> loopGameResult = loopGame(game);
        if (loopGameResult.isFailed()) {
            throw new IllegalStateException(loopGameResult.getMsg());
        }

        return game;
    }

    private static void usage() {
        System.out.println("Usage: civ5 " +
            "[-r, --random-seed <seed>] " +
            "[-h, --height <map's specific height>] " +
            "[-w, --width <map's specific width>] " +
            "[-s, --world-size <DUEL | TINY | SMALL | STANDARD | LARGE | HUGE>] " +
            "[-y, --year <start year>] " +
            "[-m, --tiles-map-generator <name>] " +
            "[-f, --text-map-file <file name>] " +
            "[-c, --civilization-count <number of civilizations>] " +
            "[-n, --nation <name>]");

        System.exit(-1);
    }
}
