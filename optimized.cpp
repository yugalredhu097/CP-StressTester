#include <iostream>
using namespace std;

int main() {
    int n;
    cin >> n;
    int sum = 0; // ❌ BUG: This will overflow on large numbers!
    for (int i = 0; i < n; i++) {
        int val;
        cin >> val;
        sum += val;
    }
    cout << sum << endl;
    return 0;
}