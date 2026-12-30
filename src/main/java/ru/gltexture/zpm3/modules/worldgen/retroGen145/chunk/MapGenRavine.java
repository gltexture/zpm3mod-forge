package ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk;

import java.util.Random;

public class MapGenRavine extends MapGenBase
{
    private float[] field_75046_d = new float[1024];

    protected void generateRavine(long par1, int par3, int par4, byte[] par5ArrayOfByte, double par6, double par8, double par10, float par12, float par13, float par14, int par15, int par16, double par17)
    {
        Random var19 = new Random(par1);
        double var20 = (double)(par3 * 16 + 8);
        double var22 = (double)(par4 * 16 + 8);
        float var24 = 0.0F;
        float var25 = 0.0F;

        if (par16 <= 0)
        {
            int var26 = this.range * 16 - 16;
            par16 = var26 - var19.nextInt(var26 / 4);
        }

        boolean var61 = false;

        if (par15 == -1)
        {
            par15 = par16 / 2;
            var61 = true;
        }

        float var27 = 1.0F;

        for (int var28 = 0; var28 < 128; ++var28)
        {
            if (var28 == 0 || var19.nextInt(3) == 0)
            {
                var27 = 1.0F + var19.nextFloat() * var19.nextFloat() * 1.0F;
            }

            this.field_75046_d[var28] = var27 * var27;
        }

        for (; par15 < par16; ++par15)
        {
            double var62 = 1.5D + (double)(MathHelper.sin((float)par15 * (float)Math.PI / (float)par16) * par12 * 1.0F);
            double var30 = var62 * par17;
            var62 *= (double)var19.nextFloat() * 0.25D + 0.75D;
            var30 *= (double)var19.nextFloat() * 0.25D + 0.75D;
            float var32 = MathHelper.cos(par14);
            float var33 = MathHelper.sin(par14);
            par6 += (double)(MathHelper.cos(par13) * var32);
            par8 += (double)var33;
            par10 += (double)(MathHelper.sin(par13) * var32);
            par14 *= 0.7F;
            par14 += var25 * 0.05F;
            par13 += var24 * 0.05F;
            var25 *= 0.8F;
            var24 *= 0.5F;
            var25 += (var19.nextFloat() - var19.nextFloat()) * var19.nextFloat() * 2.0F;
            var24 += (var19.nextFloat() - var19.nextFloat()) * var19.nextFloat() * 4.0F;

            if (var61 || var19.nextInt(4) != 0)
            {
                double var34 = par6 - var20;
                double var36 = par10 - var22;
                double var38 = (double)(par16 - par15);
                double var40 = (double)(par12 + 2.0F + 16.0F);

                if (var34 * var34 + var36 * var36 - var38 * var38 > var40 * var40)
                {
                    return;
                }

                if (par6 >= var20 - 16.0D - var62 * 2.0D && par10 >= var22 - 16.0D - var62 * 2.0D && par6 <= var20 + 16.0D + var62 * 2.0D && par10 <= var22 + 16.0D + var62 * 2.0D)
                {
                    int var42 = MathHelper.floor_double(par6 - var62) - par3 * 16 - 1;
                    int var43 = MathHelper.floor_double(par6 + var62) - par3 * 16 + 1;
                    int var44 = MathHelper.floor_double(par8 - var30) - 1;
                    int var45 = MathHelper.floor_double(par8 + var30) + 1;
                    int var46 = MathHelper.floor_double(par10 - var62) - par4 * 16 - 1;
                    int var47 = MathHelper.floor_double(par10 + var62) - par4 * 16 + 1;

                    if (var42 < 0)
                    {
                        var42 = 0;
                    }

                    if (var43 > 16)
                    {
                        var43 = 16;
                    }

                    if (var44 < 1)
                    {
                        var44 = 1;
                    }

                    if (var45 > 120)
                    {
                        var45 = 120;
                    }

                    if (var46 < 0)
                    {
                        var46 = 0;
                    }

                    if (var47 > 16)
                    {
                        var47 = 16;
                    }

                    boolean var48 = false;
                    int var49;
                    int var50;

                    for (var49 = var42; !var48 && var49 < var43; ++var49)
                    {
                        for (int var51 = var46; !var48 && var51 < var47; ++var51)
                        {
                            for (int var52 = var45 + 1; !var48 && var52 >= var44 - 1; --var52)
                            {
                                var50 = (var49 * 16 + var51) * 128 + var52;

                                if (var52 >= 0 && var52 < 128)
                                {
                                    if (par5ArrayOfByte[var50] == 8 || par5ArrayOfByte[var50] == 9)
                                    {
                                        var48 = true;
                                    }

                                    if (var52 != var44 - 1 && var49 != var42 && var49 != var43 - 1 && var51 != var46 && var51 != var47 - 1)
                                    {
                                        var52 = var44;
                                    }
                                }
                            }
                        }
                    }

                    if (!var48)
                    {
                        for (var49 = var42; var49 < var43; ++var49)
                        {
                            double var63 = ((double)(var49 + par3 * 16) + 0.5D - par6) / var62;

                            for (var50 = var46; var50 < var47; ++var50)
                            {
                                double var53 = ((double)(var50 + par4 * 16) + 0.5D - par10) / var62;
                                int var55 = (var49 * 16 + var50) * 128 + var45;
                                boolean var56 = false;

                                if (var63 * var63 + var53 * var53 < 1.0D)
                                {
                                    for (int var57 = var45 - 1; var57 >= var44; --var57)
                                    {
                                        double var58 = ((double)var57 + 0.5D - par8) / var30;

                                        if ((var63 * var63 + var53 * var53) * (double)this.field_75046_d[var57] + var58 * var58 / 6.0D < 1.0D)
                                        {
                                            byte var60 = par5ArrayOfByte[var55];

                                            if (var60 == 2)
                                            {
                                                var56 = true;
                                            }

                                            if (var60 == 1 || var60 == 3 || var60 == 2)
                                            {
                                                if (var57 < 10)
                                                {
                                                    par5ArrayOfByte[var55] = (byte)10;
                                                }
                                                else
                                                {
                                                    par5ArrayOfByte[var55] = 0;

                                                    if (var56 && par5ArrayOfByte[var55 - 1] == 3)
                                                    {
                                                        par5ArrayOfByte[var55 - 1] = this.worldObj.getBiomeGenForCoords(var49 + par3 * 16, var50 + par4 * 16).topBlock;
                                                    }
                                                }
                                            }
                                        }

                                        --var55;
                                    }
                                }
                            }
                        }

                        if (var61)
                        {
                            break;
                        }
                    }
                }
            }
        }
    }

    /**
     * Recursively called by generate() (generate) and optionally by itself.
     */
    protected void recursiveGenerate(LegacyTerrain par1World, int par2, int par3, int par4, int par5, byte[] par6ArrayOfByte)
    {
        if (this.rand.nextInt(50) == 0)
        {
            double var7 = (double)(par2 * 16 + this.rand.nextInt(16));
            double var9 = (double)(this.rand.nextInt(this.rand.nextInt(40) + 8) + 20);
            double var11 = (double)(par3 * 16 + this.rand.nextInt(16));
            byte var13 = 1;

            for (int var14 = 0; var14 < var13; ++var14)
            {
                float var15 = this.rand.nextFloat() * (float)Math.PI * 2.0F;
                float var16 = (this.rand.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float var17 = (this.rand.nextFloat() * 2.0F + this.rand.nextFloat()) * 2.0F;
                this.generateRavine(this.rand.nextLong(), par4, par5, par6ArrayOfByte, var7, var9, var11, var17, var15, var16, 0, 0, 3.0D);
            }
        }
    }
}
