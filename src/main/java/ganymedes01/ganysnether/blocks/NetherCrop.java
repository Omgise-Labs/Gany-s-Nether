package ganymedes01.ganysnether.blocks;

import java.util.ArrayList;

import ganymedes01.ganysnether.IConfigurable;
import ganymedes01.ganysnether.core.utils.NetherSoil;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCrops;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.common.EnumPlantType;

/**
 * Gany's Nether
 *
 * @author ganymedes01
 *
 */

public abstract class NetherCrop extends BlockCrops implements IConfigurable {

	@Override
	protected boolean canPlaceBlockOn(Block block) {
		return NetherSoil.isPlantableSoil(block);
	}

	/**
	 * Use our own soil list instead of asking the soil block's canSustainPlant: Netherlicious'
	 * SoulSoil returns false from canSustainPlant unconditionally, which made the spectre wheat
	 * (and any other crop on such a block) pop off and drop as items on the next update.
	 */
	@Override
	public boolean canBlockStay(World world, int x, int y, int z) {
		return canPlaceBlockOn(world.getBlock(x, y - 1, z));
	}

	@Override
	public EnumPlantType getPlantType(IBlockAccess world, int x, int y, int z) {
		return EnumPlantType.Nether;
	}

	@Override
	public ArrayList<ItemStack> getDrops(World world, int x, int y, int z, int meta, int fortune) {
		ArrayList<ItemStack> ret = super.getDrops(world, x, y, z, meta, fortune);
		boolean addSeed = true;
		for (ItemStack drop : ret)
			if (drop != null && drop.getItem() == func_149866_i() && drop.stackSize >= 1) {
				addSeed = false;
				break;
			}
		if (addSeed)
			ret.add(new ItemStack(func_149866_i(), 1, 0));

		return ret;
	}

	@Override
	public void dropBlockAsItemWithChance(World world, int x, int y, int z, int meta, float dropChance, int fortune) {
		super.dropBlockAsItemWithChance(world, x, y, z, meta, dropChance, fortune);
		if (!world.isRemote)
			if (world.rand.nextInt(30) == 15)
				dropBlockAsItem(world, x, y, z, new ItemStack(Items.rotten_flesh));
	}

	@Override
	public void func_149863_m(World world, int x, int y, int z) {
		int meta = world.getBlockMetadata(x, y, z);

		if (meta < 7)
			world.setBlockMetadataWithNotify(x, y, z, ++meta, 3);
	}
}