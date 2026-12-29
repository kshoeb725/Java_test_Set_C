package Q1;

public class Main {
	public  double  calFinal(Salary salary, Bonus bonus, Tax tax) {
		return salary.calSal(0)+bonus.calBonus(0)-tax.calTax(0);
	}
	
	public static void main(String[] args) {
		Main main = new Main();
		
		System.out.println(main.calFinal(new Salary() {
			@Override
			public double calSal(double Salary) {
				// TODO Auto-generated method stub
				return 500;
			}
		}, new Bonus() {
			@Override
			public double calBonus(double Bonus) {
				// TODO Auto-generated method stub
				return 100;
			}
		}, new Tax() {
			@Override
			public double calTax(double Tax) {
				// TODO Auto-generated method stub
				return 250;
			}
		}));
		
		Salary salary = new Salary() {
			@Override
			public double calSal(double Salary) {
				// TODO Auto-generated method stub
				return 500;
			}
		};
		
		Bonus bonus = new Bonus() {
			@Override
			public double calBonus(double Bonus) {
				// TODO Auto-generated method stub
				return 250;
			}
		};
		
		Tax tax = new Tax() {
			@Override
			public double calTax(double Tax) {
				// TODO Auto-generated method stub
				return 50;
			}
		};
		
		System.out.println(main.calFinal(salary, bonus, tax));
	}

}
