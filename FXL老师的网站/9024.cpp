#include<iostream>
#include<string>
#include<vector>
#include<map>
#include<algorithm>
#include<queue>
#include<tuple>
using namespace std;



class file
{
public:
    file(int i,string n):id(i),name(n)
    {
        //empty body
    }

    void add(int id)
    {
        son_file.push_back(id);
    }

    void sort_son_file()
    {
        sort(son_file.begin(),son_file.end());
    }

    int id;
    bool flag=true;
    string name;
    vector<int> son_file;
};

int main()
{
    int T;cin>>T;
    for(int i=0;i<T;i++)
    {
        int n;cin>>n;
        map<int,file*> m;
        for(int j=0;j<n;j++)
        {
            int id;string name;
            cin>>id>>name;
            m[id]=new file(id,name);
        }

        int l;cin>>l;
        for(int j=0;j<l;j++)
        {
            int a,b;
            cin>>a>>b;
            m[a]->add(b);
            m[b]->flag=false;
        }

        for(int j=1;j<=n;j++)
            m[j]->sort_son_file();

        queue<tuple<int,int>> que;
        for(int j=1;j<=n;j++)
            if(m[j]->flag)
                que.push(tuple<int,int>(j,1));

        cout<<"root"<<'\n';
        while(!que.empty())
        {
            tuple<int,int> temp=que.front();que.pop();
            for(int i=0;i<get<1>(temp);i++)
                cout<<"****";
            cout<<m[get<0>(temp)]->name<<"\n";
            for(int k:m[get<0>(temp)]->son_file)
                que.push(tuple<int,int>(k,get<1>(temp)+1));
        }
    }
    return 0;
}