package com.dynatrace.stha.catscoundown;

public enum Operation {

	PLUS {
		@Override
		public boolean isAllowed(int a, int b) {
			return true;
		}

		@Override
		public int calc(int a, int b, StringBuilder steps) {
			steps.append(a).append(" + ").append(b).append(" = ").append(a + b).append("\n");
			return a + b;
		}
	},
	MINUS {
		@Override
		public boolean isAllowed(int a, int b) {
			return true;
		}

		@Override
		public int calc(int a, int b, StringBuilder steps) {
			int max = Math.max(a, b);
			int min = Math.min(a, b);
			steps.append(max).append(" - ").append(min).append(" = ").append(max - min).append("\n");
			return max - min;
		}
	},
	TIMES {
		@Override
		public boolean isAllowed(int a, int b) {
			return true;
		}

		@Override
		public int calc(int a, int b, StringBuilder steps) {
			steps.append(a).append(" * ").append(b).append(" = ").append(a * b).append("\n");
			return a * b;
		}
	},
	DEVIDE {
		@Override
		public boolean isAllowed(int a, int b) {
			int min = Math.min(a, b);
			if(min == 0) {
				return false;
			}
			return a % b == 0 || b % a == 0;
		}

		@Override
		public int calc(int a, int b, StringBuilder steps) {
			int max = Math.max(a, b);
			int min = Math.min(a, b);
			steps.append(max).append(" / ").append(min).append(" = ").append(max / min).append("\n");
			return max / min; 
		}
	}
	;
	
	public abstract boolean isAllowed(int a, int b);
	
	public abstract int calc(int a, int b, StringBuilder steps);
	
}
