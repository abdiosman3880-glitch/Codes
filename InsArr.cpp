#include<iostream>
using namespace std;

int main()
{
	int arr[6], value;
	
	//Accept 5 elements
	for(int i = 0; i < 5; i++)
	{
		cin>>arr[i];
	}
	
	//Display before insertion
	for(int i = 0; i < 5; i++)
	{
		cout<<arr[i]<<" "<<endl;
	}
	
	//insertion using nested loops
	cout<<"Enter value to insert at position 2: ";
	cin>>value;
	
	for(int i = 5; i > 1; i--)
	{
		arr[i] = arr[i - 1];
	}
	arr[1] = value; 
	
	//Display after insertion
	for(int i = 0; i < 6; i++)
	{
		cout<<arr[i]<<" "<<endl;
	}
	
}
