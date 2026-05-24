#include <iostream>
using namespace std;

int main()
{
    int size;

    cout << "Enter size of arrays: ";
    cin >> size;

    int arr1[size], arr2[size];

    // Input first array
    cout << "Enter " << size << " elements for the first array: ";
    for (int i = 0; i < size; i++)
    {
        cin >> arr1[i];
    }

    // Input second array
    cout << "Enter " << size << " elements for the second array: ";
    for (int i = 0; i < size; i++)
    {
        cin >> arr2[i];
    }

    // Swapping arrays
    for (int i = 0; i < size; i++)
    {
        int temp = arr1[i];
        arr1[i] = arr2[i];
        arr2[i] = temp;
    }

    // Display swapped arrays
    cout << "\nArrays after swapping:\n";

    cout << "First array: ";
    for (int i = 0; i < size; i++)
        cout << arr1[i] << " ";

    cout << "\nSecond array: ";
    for (int i = 0; i < size; i++)
        cout << arr2[i] << " ";

    // Largest element in first array
    int largest = arr1[0];
    for (int i = 1; i < size; i++)
    {
        if (arr1[i] > largest)
            largest = arr1[i];
    }

    cout << "\nLargest element in first array (after swapping): " << largest;

    // Second largest element in second array
    int largest2 = arr2[0], secondLargest = -1;

    for (int i = 1; i < size; i++)
    {
        if (arr2[i] > largest2)
            largest2 = arr2[i];
    }

    for (int i = 0; i < size; i++)
    {
        if (arr2[i] != largest2)
        {
            if (secondLargest == -1 || arr2[i] > secondLargest)
                secondLargest = arr2[i];
        }
    }

    cout << "\nSecond largest element in second array (after swapping): " << secondLargest;

    // Finding unique element in first array
    int uniqueElement = arr1[0];
    bool foundUnique = false;

    for (int i = 0; i < size; i++)
    {
        bool isUnique = true;
        for (int j = 0; j < size; j++)
        {
            if (i != j && arr1[i] == arr1[j])
            {
                isUnique = false;
                break;
            }
        }
        if (isUnique)
        {
            uniqueElement = arr1[i];
            foundUnique = true;
            break;
        }
    }

    if (!foundUnique)
        uniqueElement = arr1[0];

    cout << "\nUnique element in first array (after swapping): " << uniqueElement;

    return 0;
}

