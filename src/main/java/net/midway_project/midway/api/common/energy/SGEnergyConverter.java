package net.midway_project.midway.api.common.energy;

import net.neoforged.neoforge.energy.IEnergyStorage;

public interface SGEnergyConverter
{
	long receiveEnergy(IEnergyStorage energyStorage, long maxReceive, boolean simulate);
	
	long extractEnergy(IEnergyStorage energyStorage, long maxExtract, boolean simulate);
	
	long getEnergyStored(IEnergyStorage energyStorage);
	
	long getEnergyCapacity(IEnergyStorage energyStorage);
}
