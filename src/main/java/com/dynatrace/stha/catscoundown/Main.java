package com.dynatrace.stha.catscoundown;

import java.util.List;

import com.google.common.collect.Lists;

public class Main {

	public static void calc(List<String> steps, int target, State state) {
		for(int i = 0; i < state.size(); i++) {
			for(int j = 1; j < state.size(); j++) {
				if(i >= j) {
					continue;
				}
				for(Operation op : Operation.values()) {
					State newState = state.calc(i, j, op);
					if(newState == null) {
						continue;
					}
					if(newState.wasTargetReached(target)) {
						steps.add(newState.getSteps());
						continue;
					}
					calc(steps, target, newState);
				}
			}
		}
	}
	
	
	public static void main(String ... args) {
		List<String> successfulSteps = Lists.newArrayList();
		
		State state = new State(1, 10, 50, 100, 75, 25);
		calc(successfulSteps, 666, state);
		
		
		System.out.println("successful steps");
		System.out.println("--------------");
		for(String successfulStep : successfulSteps) {
			System.out.println(successfulStep);
			System.out.println("--------------");
		}
	}
	
}
