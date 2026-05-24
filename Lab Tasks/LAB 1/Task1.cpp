#include <iostream>
using namespace std;

int main() {
    int amount;
    cout << "Enter amount: ";
    cin >> amount;

    int denominations[] = {5000, 1000, 500, 100, 20, 10, 5, 2, 1};
    int size = 9;

    cout << "\nMinimum notes required for Rs. " << amount << " are:\n";

    for (int i = 0; i < size; i++) {
        if (amount >= denominations[i]) {
            int count = amount / denominations[i];
            amount = amount % denominations[i];
            cout << denominations[i] << " x " << count << endl;
        }
    }

    return 0;
}

