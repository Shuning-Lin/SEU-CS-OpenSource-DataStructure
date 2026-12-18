#include<iostream>
#include<limits>
#include<string>
#include<vector>
using namespace std;

vector<int> failure_function(string t)
{
    vector<int> failure_back(t.length(),-1);
    for(int i=1;i<t.length();i++)
    {
        if(failure_back[i-1]!=-1 and t[failure_back[i-1]+1]==t[i])
            failure_back[i]=failure_back[i-1]+1;
        else
        {
            int temp = failure_back[i-1];
            while(temp!=-1 and t[failure_back[temp]+1]!=t[i])
                temp=failure_back[temp];
            if(t[temp+1]==t[i])
                failure_back[i]=temp+1;
        }
    }
    return failure_back;
}

int kmp(string s, string t)
{
    int count=0;
    int ptr_s=0,ptr_t=0;
    vector<int> failure_back = failure_function(t);
    while(ptr_s!=s.length())
    {
        if(s[ptr_s]==t[ptr_t])
        {
            ptr_s++;
            ptr_t++;
            if(ptr_t==t.length())
            {
                ptr_t=failure_back[ptr_t-1]+1;
                count++;
            }
        }
        else
        {
            if(ptr_t!=0)
                ptr_t=failure_back[ptr_t-1]+1;
            else
                ptr_s++;
        }
    }
    return count;
    
}

int main()
{
    int T;cin>>T;
    cin.ignore(numeric_limits<streamsize>::max(), '\n');
    for(int i=0;i<T;i++)
    {
        string s,t;
        cin>>s>>t;
        cout<<kmp(s,t)<<'\n';
    }
    return 0;
}