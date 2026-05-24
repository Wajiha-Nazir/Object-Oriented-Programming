#include <iostream>
using namespace std;
int main() {
    int n;
    cout<<"Enter Number of Rows: " ;
    cin >> n;
    int totalRows = 2 * n - 1;
    for (int i = 1; i <= totalRows; i++) {
        int row = i <= n ? i : totalRows - i + 1;
        int spaces = n - row;
        for (int j = 0; j < spaces; j++) {
            cout << " ";
        }
        char ch = 'A';
        for (int j = 0; j < 2 * row - 1; j++) {
            cout << ch;
            ch++;
        }
        cout << endl;
    }
    return 0;
}
