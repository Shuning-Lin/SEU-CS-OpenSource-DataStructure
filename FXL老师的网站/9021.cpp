# include<iostream>
# include<sstream>
# include<limits>
using namespace std;

int main()
{
    int T;cin>>T;
    cin.ignore(numeric_limits<streamsize>::max(),'\n');
    for(int i=0;i<T;i++)
    {
        int calculate[256]={0};
        string str;
        getline(cin,str);
        istringstream istr(str);

        char temp;
        while(istr>>temp)
            calculate[temp]+=1;

        for(int j=0;j<256;j++)
        {
            if(calculate[j]==0)
                continue;
            cout<<static_cast<char>(j)<<':'<<calculate[j]<<' ';
        }
        cout<<'\n';
    }
    return 0;
}