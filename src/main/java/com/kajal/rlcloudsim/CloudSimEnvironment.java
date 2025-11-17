package com.kajal.rlcloudsim;

import org.cloudsimplus.allocationpolicies.*;
import org.cloudsimplus.hosts.*;
import org.cloudsimplus.resources.*;
import org.cloudsimplus.vms.*;
import org.cloudsimplus.core.*;
import org.cloudsimplus.datacenters.*;
import org.cloudsimplus.schedulers.vm.*;
import java.util.*;

public class CloudSimEnvironment {

    private CloudSimPlus simulation;
    private DatacenterSimple datacenter;
    private List<Host> hostList = new ArrayList<>();

    public CloudSimEnvironment() {
        simulation = new CloudSimPlus();
        createHosts();
        createDatacenter();
    }

    private void createHosts() {
        for (int i = 0; i < 2; i++) {
            List<Pe> pes = List.of(new PeSimple(1000));

            Host host = new HostSimple(8000, 10000, 1000000, pes);
            host.setVmScheduler(new VmSchedulerTimeShared());
            hostList.add(host);
        }
    }

    private void createDatacenter() {
        datacenter = new DatacenterSimple(simulation, hostList, new VmAllocationPolicySimple());
    }

    public double[] getState() {
        double cpu = hostList.get(0).getCpuPercentUtilization();
        int vms = datacenter.getVmList().size();
        return new double[]{cpu, vms};
    }

    public void applyAction(int action) {
        if (action == 1) {
            Vm vm = new VmSimple(1000, 1);
            vm.setRam(2048).setBw(1000).setSize(10000);
            datacenter.addVm(vm); 
            System.out.println("Action: Added VM");
        }
        if (action == 2) {
            if (datacenter.getVmList().size() > 0) {
                Vm vm = datacenter.getVmList().get(0);
                vm.getHost().destroyVm(vm);
                System.out.println("Action: Removed VM");
            }
        }
    }

    public CloudSim getSimulation() {
        return simulation;
    }
}
