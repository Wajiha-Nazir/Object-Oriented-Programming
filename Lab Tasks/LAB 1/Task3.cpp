#include <iostream>
using namespace std;

void findPrimesInRange(int start, int end);

int main()
{
    int start, end;
    cout << "Enter the start number: ";
    cin >> start;
    cout << "Enter the end number: ";
    cin >> end;
    findPrimesInRange(start, end);
    return 0;
}

void findPrimesInRange(int start, int end)
{
    cout << "Prime numbers between " << start << " and " << end << " are:" << endl;
    for (int num = start + 1; num < end; num++)
    {
        if (num < 2)
            continue;
        bool isPrime = true;
        for (int i = 2; i * i <= num; i++)
        {
            if (num % i == 0)
            {
                isPrime = false;
                break;
            }
        }
        if (isPrime)
            cout << num << " ";
    }
}

