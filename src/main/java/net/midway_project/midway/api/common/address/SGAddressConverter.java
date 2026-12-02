package net.midway_project.midway.api.common.address;

public interface SGAddressConverter<A>
{
	long addressToLong(A address);
	
	A longToAddress(long longAddress);
}
