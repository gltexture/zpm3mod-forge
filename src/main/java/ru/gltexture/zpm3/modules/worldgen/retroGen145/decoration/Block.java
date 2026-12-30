package ru.gltexture.zpm3.modules.worldgen.retroGen145.decoration;

enum Material {
    solid, air, water, lava;
    boolean isLiquid(){return this==water || this==lava;}
    boolean isSolid(){return this==solid;}
}
final class Block {
    static final Block[] blocksList=new Block[256];
    static final boolean[] opaqueCubeLookup=new boolean[256];
    final int blockID;
    final Material blockMaterial;
    Block(int id){
        blockID=id;
        blockMaterial=switch(id){
            case 8,9 -> Material.water;
            case 10,11 -> Material.lava;
            case 0,6,31,32,37,38,39,40,78,83,106,111,127 -> Material.air;
            default -> Material.solid;
        };
    }
    static {
        for(int i=0;i<256;i++){
            blocksList[i]=new Block(i);
            opaqueCubeLookup[i]=blocksList[i].blockMaterial.isSolid() && i!=18 && i!=79 && i!=81;
        }
    }
    static final Block blockClay=blocksList[82];
    static final Block cactus=blocksList[81];
    static final Block cocoaPlant=blocksList[127];
    static final Block deadBush=blocksList[32];
    static final Block dirt=blocksList[3];
    static final Block grass=blocksList[2];
    static final Block gravel=blocksList[13];
    static final Block ice=blocksList[79];
    static final Block lavaMoving=blocksList[10];
    static final Block lavaStill=blocksList[11];
    static final Block leaves=blocksList[18];
    static final Block mushroomBrown=blocksList[39];
    static final Block mushroomCapBrown=blocksList[99];
    static final Block mushroomRed=blocksList[40];
    static final Block mycelium=blocksList[110];
    static final Block oreCoal=blocksList[16];
    static final Block oreDiamond=blocksList[56];
    static final Block oreGold=blocksList[14];
    static final Block oreIron=blocksList[15];
    static final Block oreLapis=blocksList[21];
    static final Block oreRedstone=blocksList[73];
    static final Block oreEmerald=blocksList[129];
    static final Block silverfish=blocksList[97];
    static final Block plantRed=blocksList[38];
    static final Block plantYellow=blocksList[37];
    static final Block pumpkin=blocksList[86];
    static final Block reed=blocksList[83];
    static final Block sand=blocksList[12];
    static final Block sapling=blocksList[6];
    static final Block stone=blocksList[1];
    static final Block tallGrass=blocksList[31];
    static final Block vine=blocksList[106];
    static final Block waterlily=blocksList[111];
    static final Block waterMoving=blocksList[8];
    static final Block waterStill=blocksList[9];
    static final Block wood=blocksList[17];
    static final Block snow=blocksList[78];
    boolean canBlockStay(World w,int x,int y,int z){return w.canPlace(blockID,x,y,z,-1);}
    boolean canPlaceBlockAt(World w,int x,int y,int z){return canBlockStay(w,x,y,z);}
    boolean canPlaceBlockOnSide(World w,int x,int y,int z,int side){return w.canPlace(blockID,x,y,z,side);}
}
