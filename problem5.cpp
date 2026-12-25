// team 13
// problem 5
#include <iostream>
using namespace std;

int main(){
	float initial = 0;
	float rate = 0;
	float usage = 0;

	cout << "Initial? ";
	cin >> initial;
	cout << "\nRate? ";
	cin >> rate;
	usage = initial;
	for(int x = 0; x < 100; x++){
		usage = rate * usage * (1 - usage);
		cout << "(" << usage << ")";
			if(usage >= 1){
				x = 100;
			}
	}

	
	return 0;
}