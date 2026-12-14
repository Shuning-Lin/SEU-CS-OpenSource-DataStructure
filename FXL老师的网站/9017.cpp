# include<iostream>
# include<vector>
# include<limits>
# include<sstream>
using namespace std;

int main()
{
    int T;cin>>T;
    cin.ignore(numeric_limits<streamsize>::max(),'\n');
    for(int i=0;i<T;i++)
    {
        string str1,str2;
        getline(cin,str1);
        getline(cin,str2);
        istringstream istr1 = istringstream(str1);
        istringstream istr2 = istringstream(str2);

        vector<char> temp1,temp2;
        char input;
        while(istr1>>input)
            temp1.push_back(input);
        while(istr2>>input)        
            temp2.push_back(input);
        if(temp1 > temp2)
            cout<<1<<'\n';
        else if(temp1 == temp2)
            cout<<0<<'\n';
        else
            cout<<-1<<'\n';
    }
    return 0;
}