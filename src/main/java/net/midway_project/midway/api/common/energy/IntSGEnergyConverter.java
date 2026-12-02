package net.midway_project.midway.api.common.energy;

import net.neoforged.neoforge.energy.IEnergyStorage;

public class IntSGEnergyConverter implements SGEnergyConverter
{
	public static final IntSGEnergyConverter INSTANCE = new IntSGEnergyConverter();
	
	@Override
	public long receiveEnergy(IEnergyStorage energyStorage, long maxReceive, boolean simulate)
	{
		return energyStorage.receiveEnergy(SGEnergyHelper.regularEnergy(maxReceive), simulate);
	}
	
	@Override
	public long extractEnergy(IEnergyStorage energyStorage, long maxExtract, boolean simulate)
	{
		return energyStorage.extractEnergy(SGEnergyHelper.regularEnergy(maxExtract), simulate);
	}
	
	@Override
	public long getEnergyStored(IEnergyStorage energyStorage)
	{
		return energyStorage.getEnergyStored();
	}
	
	@Override
	public long getEnergyCapacity(IEnergyStorage energyStorage)
	{
		return energyStorage.getMaxEnergyStored();
	}
}
