package ru.gltexture.zpm3.modules.worldgen.retroGen145.chunk;

import java.util.Random;

public class MapGenCaves extends MapGenBase
{
    /**
     * Generates a larger initial cave node than usual. Called 25% of the time.
     */
    protected void generateLargeCaveNode(long par1, int par3, int par4, byte[] par5ArrayOfByte, double par6, double par8, double par10)
    {
        this.generateCaveNode(par1, par3, par4, par5ArrayOfByte, par6, par8, par10, 1.0F + this.rand.nextFloat() * 6.0F, 0.0F, 0.0F, -1, -1, 0.5D);
    }

    /**
     * Generates a node in the current cave system recursion tree.
     */
    protected void generateCaveNode(long par1, int par3, int par4, byte[] par5ArrayOfByte, double par6, double par8, double par10, float par12, float par13, float par14, int par15, int par16, double par17)
    {
        double var19 = (double)(par3 * 16 + 8);
        double var21 = (double)(par4 * 16 + 8);
        float var23 = 0.0F;
        float var24 = 0.0F;
        Random var25 = new Random(par1);

        if (par16 <= 0)
        {
            int var26 = this.range * 16 - 16;
            par16 = var26 - var25.nextInt(var26 / 4);
        }

        boolean var62 = false;

        if (par15 == -1)
        {
            par15 = par16 / 2;
            var62 = true;
        }

        int var27 = var25.nextInt(par16 / 2) + par16 / 4;

        for (boolean var28 = var25.nextInt(6) == 0; par15 < par16; ++par15)
        {
            double var29 = 1.5D + (double)(MathHelper.sin((float)par15 * (float)Math.PI / (float)par16) * par12 * 1.0F);
            double var31 = var29 * par17;
            float var33 = MathHelper.cos(par14);
            float var34 = MathHelper.sin(par14);
            par6 += (double)(MathHelper.cos(par13) * var33);
            par8 += (double)var34;
            par10 += (double)(MathHelper.sin(par13) * var33);

            if (var28)
            {
                par14 *= 0.92F;
            }
            else
            {
                par14 *= 0.7F;
            }

            par14 += var24 * 0.1F;
            par13 += var23 * 0.1F;
            var24 *= 0.9F;
            var23 *= 0.75F;
            var24 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 2.0F;
            var23 += (var25.nextFloat() - var25.nextFloat()) * var25.nextFloat() * 4.0F;

            if (!var62 && par15 == var27 && par12 > 1.0F && par16 > 0)
            {
                this.generateCaveNode(var25.nextLong(), par3, par4, par5ArrayOfByte, par6, par8, par10, var25.nextFloat() * 0.5F + 0.5F, par13 - ((float)Math.PI / 2F), par14 / 3.0F, par15, par16, 1.0D);
                this.generateCaveNode(var25.nextLong(), par3, par4, par5ArrayOfByte, par6, par8, par10, var25.nextFloat() * 0.5F + 0.5F, par13 + ((float)Math.PI / 2F), par14 / 3.0F, par15, par16, 1.0D);
                return;
            }

            if (var62 || var25.nextInt(4) != 0)
            {
                double var35 = par6 - var19;
                double var37 = par10 - var21;
                double var39 = (double)(par16 - par15);
                double var41 = (double)(par12 + 2.0F + 16.0F);

                if (var35 * var35 + var37 * var37 - var39 * var39 > var41 * var41)
                {
                    return;
                }

                if (par6 >= var19 - 16.0D - var29 * 2.0D && par10 >= var21 - 16.0D - var29 * 2.0D && par6 <= var19 + 16.0D + var29 * 2.0D && par10 <= var21 + 16.0D + var29 * 2.0D)
                {
                    int var43 = MathHelper.floor_double(par6 - var29) - par3 * 16 - 1;
                    int var44 = MathHelper.floor_double(par6 + var29) - par3 * 16 + 1;
                    int var45 = MathHelper.floor_double(par8 - var31) - 1;
                    int var46 = MathHelper.floor_double(par8 + var31) + 1;
                    int var47 = MathHelper.floor_double(par10 - var29) - par4 * 16 - 1;
                    int var48 = MathHelper.floor_double(par10 + var29) - par4 * 16 + 1;

                    if (var43 < 0)
                    {
                        var43 = 0;
                    }

                    if (var44 > 16)
                    {
                        var44 = 16;
                    }

                    if (var45 < 1)
                    {
                        var45 = 1;
                    }

                    if (var46 > 120)
                    {
                        var46 = 120;
                    }

                    if (var47 < 0)
                    {
                        var47 = 0;
                    }

                    if (var48 > 16)
                    {
                        var48 = 16;
                    }

                    boolean var49 = false;
                    int var50;
                    int var51;

                    for (var50 = var43; !var49 && var50 < var44; ++var50)
                    {
                        for (int var52 = var47; !var49 && var52 < var48; ++var52)
                        {
                            for (int var53 = var46 + 1; !var49 && var53 >= var45 - 1; --var53)
                            {
                                var51 = (var50 * 16 + var52) * 128 + var53;

                                if (var53 >= 0 && var53 < 128)
                                {
                                    if (par5ArrayOfByte[var51] == 8 || par5ArrayOfByte[var51] == 9)
                                    {
                                        var49 = true;
                                    }

                                    if (var53 != var45 - 1 && var50 != var43 && var50 != var44 - 1 && var52 != var47 && var52 != var48 - 1)
                                    {
                                        var53 = var45;
                                    }
                                }
                            }
                        }
                    }

                    if (!var49)
                    {
                        for (var50 = var43; var50 < var44; ++var50)
                        {
                            double var63 = ((double)(var50 + par3 * 16) + 0.5D - par6) / var29;

                            for (var51 = var47; var51 < var48; ++var51)
                            {
                                double var54 = ((double)(var51 + par4 * 16) + 0.5D - par10) / var29;
                                int var56 = (var50 * 16 + var51) * 128 + var46;
                                boolean var57 = false;

                                if (var63 * var63 + var54 * var54 < 1.0D)
                                {
                                    for (int var58 = var46 - 1; var58 >= var45; --var58)
                                    {
                                        double var59 = ((double)var58 + 0.5D - par8) / var31;

                                        if (var59 > -0.7D && var63 * var63 + var59 * var59 + var54 * var54 < 1.0D)
                                        {
                                            byte var61 = par5ArrayOfByte[var56];

                                            if (var61 == 2)
                                            {
                                                var57 = true;
                                            }

                                            if (var61 == 1 || var61 == 3 || var61 == 2)
                                            {
                                                if (var58 < 10)
                                                {
                                                    par5ArrayOfByte[var56] = (byte)10;
                                                }
                                                else
                                                {
                                                    par5ArrayOfByte[var56] = 0;

                                                    if (var57 && par5ArrayOfByte[var56 - 1] == 3)
                                                    {
                                                        par5ArrayOfByte[var56 - 1] = this.worldObj.getBiomeGenForCoords(var50 + par3 * 16, var51 + par4 * 16).topBlock;
                                                    }
                                                }
                                            }
                                        }

                                        --var56;
                                    }
                                }
                            }
                        }

                        if (var62)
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
        int var7 = this.rand.nextInt(this.rand.nextInt(this.rand.nextInt(40) + 1) + 1);

        if (this.rand.nextInt(15) != 0)
        {
            var7 = 0;
        }

        for (int var8 = 0; var8 < var7; ++var8)
        {
            double var9 = (double)(par2 * 16 + this.rand.nextInt(16));
            double var11 = (double)this.rand.nextInt(this.rand.nextInt(120) + 8);
            double var13 = (double)(par3 * 16 + this.rand.nextInt(16));
            int var15 = 1;

            if (this.rand.nextInt(4) == 0)
            {
                this.generateLargeCaveNode(this.rand.nextLong(), par4, par5, par6ArrayOfByte, var9, var11, var13);
                var15 += this.rand.nextInt(4);
            }

            for (int var16 = 0; var16 < var15; ++var16)
            {
                float var17 = this.rand.nextFloat() * (float)Math.PI * 2.0F;
                float var18 = (this.rand.nextFloat() - 0.5F) * 2.0F / 8.0F;
                float var19 = this.rand.nextFloat() * 2.0F + this.rand.nextFloat();

                if (this.rand.nextInt(10) == 0)
                {
                    var19 *= this.rand.nextFloat() * this.rand.nextFloat() * 3.0F + 1.0F;
                }

                this.generateCaveNode(this.rand.nextLong(), par4, par5, par6ArrayOfByte, var9, var11, var13, var19, var17, var18, 0, 0, 1.0D);
            }
        }
    }
}
