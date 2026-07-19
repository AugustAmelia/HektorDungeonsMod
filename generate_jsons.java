import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class generate_jsons {
    public static void main(String[] args) throws IOException {
        String modId = "hektordungeons";
        String baseDir = "C:\\Projects-Antigravity\\HektorDungeonsMod\\src\\main\\resources\\data\\hektordungeons";

        new File(baseDir + "\\worldgen\\template_pool").mkdirs();
        new File(baseDir + "\\worldgen\\structure").mkdirs();
        new File(baseDir + "\\worldgen\\structure_set").mkdirs();
        new File(baseDir + "\\tags\\worldgen\\biome\\has_structure").mkdirs();

        String[][] structures = {
            {"crimson_dungeon", "underground", "[\"minecraft:dark_forest\"]", "32", "8", "12345"},
            {"small_dungeon", "underground", "\"#minecraft:is_overworld\"", "20", "5", "23456"},
            {"medium_dungeon", "surface", "\"#minecraft:is_overworld\"", "30", "10", "34567"},
            {"mythic_dungeon", "surface", "\"#minecraft:is_overworld\"", "40", "15", "45678"},
            {"dungeon_town", "surface", "\"#minecraft:is_mountain\"", "50", "20", "56789"},
            {"haunted_dungeon", "surface", "[\"minecraft:swamp\", \"minecraft:mangrove_swamp\", \"minecraft:dark_forest\"]", "35", "10", "67890"},
            {"aztec_dungeon", "underground", "\"#minecraft:is_jungle\"", "40", "10", "78901"},
            {"nether_dungeon", "nether", "\"#minecraft:is_nether\"", "100", "25", "89012"},
            {"desert_dungeon", "underground", "\"#minecraft:has_structure/desert_pyramid\"", "40", "15", "90123"},
            {"pirate_multiroom_dungeon", "underground", "\"#minecraft:is_beach\"", "40", "10", "11234"}
        };

        for (String[] struct : structures) {
            String name = struct[0];
            String y = struct[1];
            String biomes = struct[2];
            String spacing = struct[3];
            String separation = struct[4];
            String salt = struct[5];

            // template pool
            String pool = "{\n" +
                    "  \"name\": \"" + modId + ":" + name + "\",\n" +
                    "  \"fallback\": \"minecraft:empty\",\n" +
                    "  \"elements\": [\n" +
                    "    {\n" +
                    "      \"weight\": 1,\n" +
                    "      \"element\": {\n" +
                    "        \"element_type\": \"minecraft:single_pool_element\",\n" +
                    "        \"location\": \"" + modId + ":" + name + "\",\n" +
                    "        \"projection\": \"rigid\",\n" +
                    "        \"processors\": \"minecraft:empty\"\n" +
                    "      }\n" +
                    "    }\n" +
                    "  ]\n" +
                    "}";
            write(baseDir + "\\worldgen\\template_pool\\" + name + ".json", pool);

            // structure
            String structure = "{\n" +
                    "  \"type\": \"minecraft:jigsaw\",\n" +
                    "  \"biomes\": \"#" + modId + ":has_structure/" + name + "\",\n" +
                    "  \"step\": \"" + (y.equals("surface") ? "surface_structures" : "underground_structures") + "\",\n" +
                    "  \"spawn_overrides\": {},\n" +
                    "  \"start_pool\": \"" + modId + ":" + name + "\",\n" +
                    "  \"size\": 1,\n" +
                    "  \"max_distance_from_center\": 80,\n" +
                    "  \"use_expansion_hack\": false,\n" +
                    "  \"terrain_adaptation\": \"beard_box\",\n" +
                    "  \"start_height\": ";
            
            if (y.equals("surface")) {
                structure += "{\"absolute\": 0},\n  \"project_start_to_heightmap\": \"WORLD_SURFACE_WG\"\n}";
            } else if (y.equals("underground")) {
                structure += "{\n    \"type\": \"minecraft:uniform\",\n    \"min_inclusive\": {\"absolute\": -40},\n    \"max_inclusive\": {\"absolute\": 30}\n  }\n}";
            } else if (y.equals("nether")) {
                structure += "{\"absolute\": 32}\n}";
            }

            write(baseDir + "\\worldgen\\structure\\" + name + ".json", structure);

            // structure set
            String structureSet = "{\n" +
                    "  \"structures\": [\n" +
                    "    {\n" +
                    "      \"structure\": \"" + modId + ":" + name + "\",\n" +
                    "      \"weight\": 1\n" +
                    "    }\n" +
                    "  ],\n" +
                    "  \"placement\": {\n" +
                    "    \"type\": \"minecraft:random_spread\",\n" +
                    "    \"spacing\": " + spacing + ",\n" +
                    "    \"separation\": " + separation + ",\n" +
                    "    \"salt\": " + salt + "\n" +
                    "  }\n" +
                    "}";
            write(baseDir + "\\worldgen\\structure_set\\" + name + ".json", structureSet);

            // biome tag
            String biomeTag = "{\n" +
                    "  \"replace\": false,\n" +
                    "  \"values\": " + (biomes.startsWith("[") ? biomes : "[" + biomes + "]") + "\n" +
                    "}";
            write(baseDir + "\\tags\\worldgen\\biome\\has_structure\\" + name + ".json", biomeTag);
        }
        System.out.println("Done!");
    }

    private static void write(String path, String content) throws IOException {
        FileWriter w = new FileWriter(path);
        w.write(content);
        w.close();
    }
}
