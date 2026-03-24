#include<iostream>

using namespace std;

int main()
{
	double length, width, area, perimeter;
	
	cout<<"Enter Length: "<<endl;
	cin>>length;
	cout<<"Enter Width: "<<endl;
	cin>>width;
	
	area = length * width;
	perimeter = 2*(length * width);
	
	cout<<"The area is: "<<area<<endl;
	cout<<"The perimeter is: "<<perimeter<<endl;
	
	 
	return 0;
}
