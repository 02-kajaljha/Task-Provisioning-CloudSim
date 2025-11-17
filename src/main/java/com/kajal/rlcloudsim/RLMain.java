package com.kajal.rlcloudsim;

public class RLMain {

    public static void main(String[] args) {

        CloudSimEnvironment env = new CloudSimEnvironment();

        for (int t = 0; t < 1000; t += 10) {

            double[] state = env.getState();

            int action = PythonAgentClient.getAction(state);

            env.applyAction(action);

            env.getSimulation().runFor(10);
        }

        System.out.println("Simulation Finished.");
    }
}
