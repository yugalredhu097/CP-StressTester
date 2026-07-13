#include <iostream>
using namespace std;

int main() {
    int n;
    if (!(cin >> n)) return 0;
    long long sum = 0; // Safe data type
    for (int i = 0; i < n; i++) {
        int val;
        cin >> val;
        sum += val;
    }
    cout << sum << endl;
    return 0;
}