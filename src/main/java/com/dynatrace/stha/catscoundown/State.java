package com.dynatrace.stha.catscoundown;

public class State {

	private final int[] numbers;
	private final StringBuilder steps;
	private final int lastResult;
	
	public State(int ... numbers) {
		this(numbers, new StringBuilder(), 0);
	}
	
	public State(int[] numbers, StringBuilder steps, int lastResult) {
		this.numbers = numbers;
		this.steps = steps;
		this.lastResult = lastResult;
	}
	
	public State calc(int firstIndex, int secondIndex, Operation operation) {
		if(numbers.length <= 1) {
			return null;
		}
		if(firstIndex == secondIndex) {
			return null;
		}
		if(!operation.isAllowed(numbers[firstIndex], numbers[secondIndex])) {
			return null;
		}
		StringBuilder newSteps = new StringBuilder(steps.toString());
		int newVal = operation.calc(numbers[firstIndex], numbers[secondIndex], newSteps);
		int[] newNumbers = new int[ numbers.length - 1 ];
		int i = 0;
		for(int j = 0; j < numbers.length; j++) {
			if(j == firstIndex || j == secondIndex) {
				continue;
			}
			newNumbers[i++] = numbers[j];
		}
		newNumbers[ numbers.length - 2 ] = newVal;
		return new State(newNumbers, newSteps, newVal);
	}
	
	public String getSteps() {
		return steps.toString();
	}
	
	public boolean wasTargetReached(int target) {
		return lastResult == target;
	}
	
	public int size() {
		return numbers.length;
	}
}
