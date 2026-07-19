import os
import json

mod_id = "hektordungeons"
base_dir = r"C:\Projects-Antigravity\HektorDungeonsMod\src\main\resources\data\hektordungeons"

structures = [
    {"name": "crimson_dungeon", "y": "underground", "biomes": "#minecraft:has_structure/mansion", "spacing": 32, "separation": 8, "salt": 12345},
    {"name": "small_dungeon", "y": "underground", "biomes": "#minecraft:is_overworld", "spacing": 20, "separation": 5, "salt": 23456},
    {"name": "medium_dungeon", "y": "surface", "biomes": "#minecraft:is_overworld", "spacing": 30, "separation": 10, "salt": 34567},
    {"name": "mythic_dungeon", "y": "surface", "biomes": "#minecraft:is_overworld", "spacing": 40, "separation": 15, "salt": 45678},
    {"name": "dungeon_town", "y": "surface", "biomes": "#minecraft:is_mountain", "spacing": 50, "separation": 20, "salt": 56789},
    {"name": "haunted_dungeon", "y": "surface", "biomes": ["minecraft:swamp", "minecraft:mangrove_swamp", "minecraft:dark_forest"], "spacing": 35, "separation": 10, "salt": 67890},
    {"name": "aztec_dungeon", "y": "underground", "biomes": "#minecraft:is_jungle", "spacing": 40, "separation": 10, "salt": 78901},
    {"name": "nether_dungeon", "y": "nether", "biomes": "#minecraft:is_nether", "spacing": 60, "separation": 25, "salt": 89012},
    {"name": "desert_dungeon", "y": "underground", "biomes": "#minecraft:has_structure/desert_pyramid", "spacing": 40, "separation": 15, "salt": 90123},
    {"name": "pirate_multiroom_dungeon", "y": "underground", "biomes": "#minecraft:is_beach", "spacing": 40, "separation": 10, "salt": 11234}
]

os.makedirs(os.path.join(base_dir, "worldgen/template_pool"), exist_ok=True)
os.makedirs(os.path.join(base_dir, "worldgen/structure"), exist_ok=True)
os.makedirs(os.path.join(base_dir, "worldgen/structure_set"), exist_ok=True)
os.makedirs(os.path.join(base_dir, "tags/worldgen/biome/has_structure"), exist_ok=True)

for struct in structures:
    name = struct["name"]
    
    # Template Pool
    pool = {
      "name": f"{mod_id}:{name}",
      "fallback": "minecraft:empty",
      "elements": [
        {
          "weight": 1,
          "element": {
            "element_type": "minecraft:single_pool_element",
            "location": f"{mod_id}:{name}",
            "projection": "rigid",
            "processors": "minecraft:empty"
          }
        }
      ]
    }
    with open(os.path.join(base_dir, f"worldgen/template_pool/{name}.json"), "w") as f:
        json.dump(pool, f, indent=2)

    # Structure
    structure = {
      "type": "minecraft:jigsaw",
      "biomes": f"#{mod_id}:has_structure/{name}",
      "step": "surface_structures" if struct["y"] == "surface" else "underground_structures",
      "spawn_overrides": {},
      "start_pool": f"{mod_id}:{name}",
      "size": 1,
      "max_distance_from_center": 80,
      "use_expansion_hack": False,
      "terrain_adaptation": "beard_box",
      "start_height": {}
    }
    
    if struct["y"] == "surface":
        structure["start_height"] = {"absolute": 0}
        structure["project_start_to_heightmap"] = "WORLD_SURFACE_WG"
    elif struct["y"] == "underground":
        structure["start_height"] = {
          "type": "minecraft:uniform",
          "min_inclusive": {"absolute": -40},
          "max_inclusive": {"absolute": 30}
        }
    elif struct["y"] == "nether":
        structure["start_height"] = {"absolute": 32}
        
    with open(os.path.join(base_dir, f"worldgen/structure/{name}.json"), "w") as f:
        json.dump(structure, f, indent=2)

    # Structure Set
    structure_set = {
      "structures": [
        {
          "structure": f"{mod_id}:{name}",
          "weight": 1
        }
      ],
      "placement": {
        "type": "minecraft:random_spread",
        "spacing": struct["spacing"],
        "separation": struct["separation"],
        "salt": struct["salt"]
      }
    }
    with open(os.path.join(base_dir, f"worldgen/structure_set/{name}.json"), "w") as f:
        json.dump(structure_set, f, indent=2)

    # Biome Tag
    biome_tag = {
      "replace": False,
      "values": struct["biomes"] if isinstance(struct["biomes"], list) else [struct["biomes"]]
    }
    with open(os.path.join(base_dir, f"tags/worldgen/biome/has_structure/{name}.json"), "w") as f:
        json.dump(biome_tag, f, indent=2)
